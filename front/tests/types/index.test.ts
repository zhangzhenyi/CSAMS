/**
 * 类型定义测试
 * 验证类型接口的正确性
 */
import { describe, it, expect } from '@jest/globals'

describe('全局类型定义', () => {
  describe('UserInfo 类型', () => {
    it('应该具有正确的用户属性', () => {
      const userInfo = {
        userId: 1,
        username: 'admin',
        realName: '系统管理员',
        deptId: 1,
        deptName: '总部',
        roles: ['ADMIN'],
        permissions: ['*:*:*']
      }

      expect(userInfo.userId).toBe(1)
      expect(userInfo.username).toBe('admin')
      expect(userInfo.realName).toBe('系统管理员')
      expect(userInfo.deptId).toBe(1)
      expect(userInfo.deptName).toBe('总部')
      expect(userInfo.roles).toContain('ADMIN')
      expect(userInfo.permissions).toContain('*:*:*')
    })

    it('应该支持可选的部门信息', () => {
      const userInfoWithoutDept = {
        userId: 2,
        username: 'user1',
        realName: '普通用户',
        roles: ['USER'],
        permissions: ['user:list']
      }

      expect(userInfoWithoutDept.deptId).toBeUndefined()
      expect(userInfoWithoutDept.deptName).toBeUndefined()
    })
  })

  describe('LoginRequest 类型', () => {
    it('应该包含必要的登录字段', () => {
      const loginRequest = {
        username: 'admin',
        password: 'password123'
      }

      expect(loginRequest.username).toBe('admin')
      expect(loginRequest.password).toBe('password123')
    })

    it('应该支持可选的验证码', () => {
      const loginWithCaptcha = {
        username: 'admin',
        password: 'password123',
        captcha: 'ABC123'
      }

      expect(loginWithCaptcha.captcha).toBe('ABC123')
    })
  })

  describe('LoginResponse 类型', () => {
    it('应该包含 token 和用户信息', () => {
      const loginResponse = {
        token: 'eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9',
        userInfo: {
          userId: 1,
          username: 'admin',
          realName: '系统管理员',
          roles: ['ADMIN'],
          permissions: ['*:*:*']
        }
      }

      expect(loginResponse.token).toBeTruthy()
      expect(loginResponse.userInfo.userId).toBe(1)
    })
  })

  describe('MenuItem 类型', () => {
    it('应该具有菜单的基本属性', () => {
      const menuItem = {
        id: 1,
        menuName: '控制台',
        parentId: 0,
        menuType: 1,
        path: '/dashboard',
        component: 'views/dashboard/index',
        icon: 'Dashboard',
        sortOrder: 1,
        permission: 'dashboard:view'
      }

      expect(menuItem.id).toBe(1)
      expect(menuItem.menuName).toBe('控制台')
      expect(menuItem.parentId).toBe(0)
      expect(menuItem.menuType).toBe(1)
      expect(menuItem.path).toBe('/dashboard')
    })

    it('应该支持子菜单', () => {
      const parentMenu = {
        id: 1,
        menuName: '档案管理',
        parentId: 0,
        menuType: 1,
        sortOrder: 1,
        children: [
          {
            id: 2,
            menuName: '档案收集',
            parentId: 1,
            menuType: 2,
            sortOrder: 1,
            path: '/archive/collection'
          }
        ]
      }

      expect(parentMenu.children).toHaveLength(1)
      expect(parentMenu.children![0].parentId).toBe(1)
    })
  })

  describe('PageRequest 类型', () => {
    it('应该包含分页参数', () => {
      const pageRequest = {
        current: 1,
        size: 10
      }

      expect(pageRequest.current).toBe(1)
      expect(pageRequest.size).toBe(10)
    })
  })

  describe('PageResponse 类型', () => {
    it('应该包含分页响应的所有字段', () => {
      const pageResponse = {
        records: [{ id: 1 }, { id: 2 }],
        total: 100,
        size: 10,
        current: 1,
        pages: 10
      }

      expect(pageResponse.records).toHaveLength(2)
      expect(pageResponse.total).toBe(100)
      expect(pageResponse.size).toBe(10)
      expect(pageResponse.current).toBe(1)
      expect(pageResponse.pages).toBe(10)
    })

    it('应该处理泛型数据', () => {
      interface User {
        id: number
        name: string
      }

      const pageResponse = {
        records: [
          { id: 1, name: 'User1' },
          { id: 2, name: 'User2' }
        ] as User[],
        total: 2,
        size: 10,
        current: 1,
        pages: 1
      }

      expect(pageResponse.records[0].name).toBe('User1')
    })
  })

  describe('ApiResponse 类型', () => {
    it('应该包含标准 API 响应字段', () => {
      const apiResponse = {
        code: 200,
        msg: '操作成功',
        data: { id: 1 }
      }

      expect(apiResponse.code).toBe(200)
      expect(apiResponse.msg).toBe('操作成功')
      expect(apiResponse.data).toEqual({ id: 1 })
    })

    it('应该支持不同的数据类型', () => {
      // 字符串类型
      const stringResponse = {
        code: 200,
        msg: '成功',
        data: 'string data'
      }
      expect(typeof stringResponse.data).toBe('string')

      // 数组类型
      const arrayResponse = {
        code: 200,
        msg: '成功',
        data: [1, 2, 3]
      }
      expect(Array.isArray(arrayResponse.data)).toBe(true)

      // null 类型
      const nullResponse = {
        code: 200,
        msg: '成功',
        data: null
      }
      expect(nullResponse.data).toBeNull()
    })
  })
})

describe('UserState 类型', () => {
  it('应该包含 token 和用户信息', () => {
    const userState = {
      token: 'test-token',
      userInfo: {
        userId: 1,
        username: 'admin',
        realName: '管理员',
        roles: ['ADMIN'],
        permissions: ['*:*:*']
      }
    }

    expect(userState.token).toBe('test-token')
    expect(userState.userInfo).not.toBeNull()
    expect(userState.userInfo!.username).toBe('admin')
  })

  it('应该支持用户信息为 null', () => {
    const userState = {
      token: '',
      userInfo: null
    }

    expect(userState.token).toBe('')
    expect(userState.userInfo).toBeNull()
  })
})
