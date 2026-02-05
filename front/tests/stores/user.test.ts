import { setActivePinia, createPinia } from 'pinia'
import { useUserStore } from '@/stores/user'
import * as authApiModule from '@/api/auth'
import { jest } from '@jest/globals'

// Mock authApi
jest.mock('@/api/auth', () => ({
  authApi: {
    login: jest.fn(),
    logout: jest.fn(),
    getCurrentUser: jest.fn(),
    getMenuTree: jest.fn()
  }
}))

describe('User Store', () => {
  let userStore: ReturnType<typeof useUserStore>

  beforeEach(() => {
    setActivePinia(createPinia())
    userStore = useUserStore()
    jest.clearAllMocks()
  })

  describe('登录功能', () => {
    it('应该成功登录并保存token', async () => {
      const mockLoginData = {
        username: 'admin',
        password: 'Csams@2024'
      }

      const mockResponse = {
        token: 'mock-token-12345',
        userInfo: {
          userId: 1,
          username: 'admin',
          realName: '系统管理员',
          deptId: 1,
          roles: ['ADMIN'],
          permissions: ['*:*:*']
        }
      }

      jest.mocked(authApiModule.authApi.login).mockResolvedValue({ data: mockResponse })

      await userStore.login(mockLoginData)

      expect(userStore.token).toBe('mock-token-12345')
      expect(localStorage.getItem('token')).toBe('mock-token-12345')
      expect(userStore.userInfo).toEqual(mockResponse.userInfo)
    })

    it('登录失败应该抛出错误', async () => {
      const mockLoginData = {
        username: 'invalid',
        password: 'wrong'
      }

      jest.mocked(authApiModule.authApi.login).mockRejectedValue(new Error('用户名或密码错误'))

      await expect(userStore.login(mockLoginData)).rejects.toThrow('用户名或密码错误')
    })
  })

  describe('登出功能', () => {
    beforeEach(() => {
      userStore.token = 'test-token'
      userStore.userInfo = {
        userId: 1,
        username: 'admin',
        realName: '管理员',
        deptId: 1,
        roles: ['ADMIN'],
        permissions: ['*:*:*']
      }
      localStorage.setItem('token', 'test-token')
      localStorage.setItem('userInfo', JSON.stringify({
        userId: 1,
        username: 'admin',
        realName: '管理员',
        deptId: 1,
        roles: ['ADMIN'],
        permissions: ['*:*:*']
      }))
    })

    it('应该清除token和用户信息', async () => {
      jest.mocked(authApiModule.authApi.logout).mockResolvedValue({} as any)

      await userStore.logout()

      expect(userStore.token).toBe('')
      expect(userStore.userInfo).toBeNull()
      expect(userStore.menuTree).toEqual([])
      expect(localStorage.getItem('token')).toBeNull()
      expect(localStorage.getItem('userInfo')).toBeNull()
      expect(authApiModule.authApi.logout).toHaveBeenCalled()
    })

    it('即使登出API失败也应该清除本地状态', async () => {
      jest.mocked(authApiModule.authApi.logout).mockRejectedValue(new Error('网络错误'))

      // logout 函数有 try-finally，即使 API 失败也会清除本地状态
      // 但是 Promise 仍会 reject，所以需要用 try-catch 捕获
      try {
        await userStore.logout()
      } catch (error) {
        // 忽略错误，验证状态已被清除
      }

      expect(userStore.token).toBe('')
      expect(userStore.userInfo).toBeNull()
      expect(localStorage.getItem('token')).toBeNull()
    })
  })

  describe('获取当前用户信息', () => {
    it('应该获取并更新用户信息', async () => {
      const mockUserInfo = {
        userId: 1,
        username: 'admin',
        realName: '系统管理员',
        deptId: 1,
        roles: ['ADMIN'],
        permissions: ['*:*:*']
      }

      jest.mocked(authApiModule.authApi.getCurrentUser).mockResolvedValue({ data: { userInfo: mockUserInfo } })

      await userStore.getCurrentUser()

      expect(userStore.userInfo).toEqual(mockUserInfo)
      expect(localStorage.getItem('userInfo')).toBe(JSON.stringify(mockUserInfo))
    })
  })

  describe('获取菜单树', () => {
    it('应该获取并设置菜单树', async () => {
      const mockMenuTree = [
        { id: 1, name: '首页', path: '/dashboard' },
        { id: 2, name: '档案管理', path: '/archive' }
      ]

      jest.mocked(authApiModule.authApi.getMenuTree).mockResolvedValue({ data: mockMenuTree })

      await userStore.getMenuTree()

      expect(userStore.menuTree).toEqual(mockMenuTree)
    })
  })

  describe('权限检查', () => {
    beforeEach(() => {
      userStore.userInfo = {
        userId: 1,
        username: 'admin',
        realName: '系统管理员',
        deptId: 1,
        roles: ['ADMIN'],
        permissions: ['*:*:*', 'user:list', 'user:add', 'user:edit', 'user:delete']
      }
    })

    it('管理员应该有所有权限', () => {
      expect(userStore.hasPermission('user:list')).toBe(true)
      expect(userStore.hasPermission('user:add')).toBe(true)
      expect(userStore.hasPermission('user:edit')).toBe(true)
      expect(userStore.hasPermission('user:delete')).toBe(true)
      expect(userStore.hasPermission('archive:list')).toBe(true)
    })

    it('应该正确判断具体权限', () => {
      userStore.userInfo.permissions = ['user:list', 'user:add']
      expect(userStore.hasPermission('user:list')).toBe(true)
      expect(userStore.hasPermission('archive:list')).toBe(false)
    })

    it('应该有角色', () => {
      expect(userStore.hasRole('ADMIN')).toBe(true)
      expect(userStore.hasRole('USER')).toBe(false)
    })

    it('小写admin角色应该匹配所有角色', () => {
      // 当用户有 'admin' 角色时，hasRole 函数会返回 true（特殊处理）
      userStore.userInfo.roles = ['admin']
      expect(userStore.hasRole('ADMIN')).toBe(true)
      expect(userStore.hasRole('USER')).toBe(true) // admin 角色可以匹配任何角色
    })
  })

  describe('计算属性', () => {
    it('isLoggedIn应该根据token计算', () => {
      userStore.token = ''
      expect(userStore.isLoggedIn).toBe(false)

      userStore.token = 'valid-token'
      expect(userStore.isLoggedIn).toBe(true)
    })

    it('roles应该根据userInfo计算', () => {
      userStore.userInfo = null
      expect(userStore.roles).toEqual([])

      userStore.userInfo = {
        userId: 1,
        username: 'admin',
        realName: '管理员',
        deptId: 1,
        roles: ['ADMIN', 'USER'],
        permissions: []
      }
      expect(userStore.roles).toEqual(['ADMIN', 'USER'])
    })

    it('permissions应该根据userInfo计算', () => {
      userStore.userInfo = null
      expect(userStore.permissions).toEqual([])

      userStore.userInfo = {
        userId: 1,
        username: 'admin',
        realName: '管理员',
        deptId: 1,
        roles: [],
        permissions: ['user:list', 'user:add']
      }
      expect(userStore.permissions).toEqual(['user:list', 'user:add'])
    })
  })
})
