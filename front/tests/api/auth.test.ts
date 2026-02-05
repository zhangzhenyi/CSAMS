import { authApi } from '@/api/auth'
import { beforeEach, describe, it, jest, expect } from '@jest/globals'

// Mock http module
const mockPost = jest.fn()
const mockGet = jest.fn()

jest.mock('@/utils/request', () => ({
  http: {
    post: (...args: unknown[]) => mockPost(...args),
    get: (...args: unknown[]) => mockGet(...args)
  }
}))

// eslint-disable-next-line @typescript-eslint/no-explicit-any
type MockResponse = { code: number; msg: string; data: unknown }

describe('认证API测试', () => {
  beforeEach(() => {
    mockPost.mockClear()
    mockGet.mockClear()
    jest.clearAllMocks()
  })

  describe('登录API', () => {
    it('应该成功登录', async () => {
      const mockLoginData = {
        username: 'admin',
        password: 'Csams@2024'
      }

      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: {
          token: 'eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.test',
          userInfo: {
            userId: 1,
            username: 'admin',
            realName: '系统管理员',
            deptId: 1,
            deptName: '总部',
            position: '系统管理员',
            roles: ['ADMIN'],
            permissions: ['*:*:*']
          }
        }
      }

      mockPost.mockResolvedValue(mockResponse)

      const response = await authApi.login(mockLoginData)

      expect(mockPost).toHaveBeenCalledWith('/api/auth/login', mockLoginData)
      expect(response.code).toBe(200)
      expect(response.data.token).toBeDefined()
      expect(response.data.userInfo.userId).toBe(1)
      expect(response.data.userInfo.username).toBe('admin')
    })

    it('应该处理登录失败', async () => {
      const mockLoginData = {
        username: 'invalid',
        password: 'wrong'
      }

      const mockResponse = {
        code: 1002,
        msg: '密码错误',
        data: null
      }

      mockPost.mockResolvedValue(mockResponse)

      const response = await authApi.login(mockLoginData)

      expect(response.code).toBe(1002)
      expect(response.msg).toBe('密码错误')
      expect(response.data).toBeNull()
    })

    it('应该处理用户不存在', async () => {
      const mockLoginData = {
        username: 'nonexistent',
        password: 'test'
      }

      const mockResponse = {
        code: 1006,
        msg: '用户不存在',
        data: null
      }

      mockPost.mockResolvedValue(mockResponse)

      const response = await authApi.login(mockLoginData)

      expect(response.code).toBe(1006)
      expect(response.msg).toBe('用户不存在')
    })
  })

  describe('登出API', () => {
    it('应该成功登出', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: null
      }

      mockPost.mockResolvedValue(mockResponse)

      const response = await authApi.logout()

      expect(mockPost).toHaveBeenCalledWith('/api/auth/logout')
      expect(response.code).toBe(200)
      expect(response.msg).toBe('操作成功')
    })
  })

  describe('获取当前用户信息', () => {
    it('应该成功获取用户信息', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: {
          token: 'test-token',
          userInfo: {
            userId: 1,
            username: 'admin',
            realName: '系统管理员',
            deptId: 1,
            roles: ['ADMIN'],
            permissions: ['*:*:*']
          }
        }
      }

      mockGet.mockResolvedValue(mockResponse)

      const response = await authApi.getCurrentUser()

      expect(mockGet).toHaveBeenCalledWith('/api/auth/currentUser')
      expect(response.code).toBe(200)
      expect(response.data.userInfo).toBeDefined()
      expect(response.data.userInfo.userId).toBe(1)
    })
  })

  describe('获取用户菜单', () => {
    it('应该成功获取菜单树', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: [
          {
            id: 1,
            menuName: '控制台',
            path: '/dashboard',
            icon: 'Dashboard',
            parentId: 0,
            children: []
          },
          {
            id: 2,
            menuName: '档案管理',
            path: '/archive',
            icon: 'Document',
            parentId: 0,
            children: [
              {
                id: 3,
                menuName: '档案收集',
                path: '/archive/collection',
                icon: 'Folder',
                parentId: 2
              }
            ]
          }
        ]
      }

      mockGet.mockResolvedValue(mockResponse)

      const response = await authApi.getMenuTree()

      expect(mockGet).toHaveBeenCalledWith('/api/auth/menu')
      expect(response.code).toBe(200)
      expect(response.data).toBeDefined()
      expect(response.data).toBeInstanceOf(Array)
      expect(response.data.length).toBeGreaterThan(0)
      expect(response.data[0].children).toBeDefined()
    })
  })
})
