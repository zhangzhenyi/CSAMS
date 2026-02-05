import { userApi } from '@/api/user'
import { http } from '@/utils/request'
import { beforeEach, describe, it, jest } from '@jest/globals'

// Mock http module
jest.mock('@/utils/request', () => ({
  http: {
    get: jest.fn(),
    post: jest.fn(),
    put: jest.fn(),
    delete: jest.fn(),
  },
}))

describe('userApi', () => {
  const mockHttp = http as jest.Mocked<typeof http>

  beforeEach(() => {
    jest.clearAllMocks()
  })

  describe('page', () => {
    it('should fetch user page with default parameters', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: {
          records: [
            { id: 1, userName: 'admin', realName: '管理员', status: 1 },
            { id: 2, userName: 'user1', realName: '普通用户', status: 1 },
          ],
          total: 2,
          size: 10,
          current: 1,
        },
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await userApi.page({})

      expect(mockHttp.get).toHaveBeenCalledWith('/api/user/page', { params: {} })
      expect(result).toEqual(mockResponse)
    })

    it('should fetch user page with custom parameters', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: {
          records: [{ id: 1, userName: 'admin', realName: '管理员', status: 1 }],
          total: 1,
          size: 20,
          current: 2,
        },
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await userApi.page({ current: 2, size: 20, userName: 'admin' })

      expect(mockHttp.get).toHaveBeenCalledWith('/api/user/page', {
        params: { current: 2, size: 20, userName: 'admin' },
      })
      expect(result).toEqual(mockResponse)
    })
  })

  describe('getById', () => {
    it('should fetch user by id', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: { id: 1, userName: 'admin', realName: '管理员', status: 1 },
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await userApi.getById(1)

      expect(mockHttp.get).toHaveBeenCalledWith('/api/user/1')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('getByUserName', () => {
    it('should fetch user by username', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: { id: 1, userName: 'admin', realName: '管理员', status: 1 },
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await userApi.getByUserName('admin')

      expect(mockHttp.get).toHaveBeenCalledWith('/api/user/username/admin')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('add', () => {
    it('should add new user', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      const newUser = {
        userName: 'newuser',
        realName: '新用户',
        password: '123456',
        phone: '13800138000',
        email: 'newuser@example.com',
        deptId: 1,
        position: '员工',
        status: 1,
      }

      mockHttp.post.mockResolvedValue(mockResponse)

      const result = await userApi.add(newUser)

      expect(mockHttp.post).toHaveBeenCalledWith('/api/user', newUser)
      expect(result).toEqual(mockResponse)
    })
  })

  describe('update', () => {
    it('should update user', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      const updatedUser = {
        id: 1,
        userName: 'admin',
        realName: '管理员更新',
        phone: '13900139000',
        email: 'admin@example.com',
        deptId: 1,
        position: '管理员',
        status: 1,
      }

      mockHttp.put.mockResolvedValue(mockResponse)

      const result = await userApi.update(updatedUser)

      expect(mockHttp.put).toHaveBeenCalledWith('/api/user', updatedUser)
      expect(result).toEqual(mockResponse)
    })
  })

  describe('delete', () => {
    it('should delete user', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      mockHttp.delete.mockResolvedValue(mockResponse)

      const result = await userApi.delete(1)

      expect(mockHttp.delete).toHaveBeenCalledWith('/api/user/1')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('deleteBatch', () => {
    it('should batch delete users', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      mockHttp.delete.mockResolvedValue(mockResponse)

      const result = await userApi.deleteBatch([1, 2, 3])

      expect(mockHttp.delete).toHaveBeenCalledWith('/api/user/batch', { params: { ids: [1, 2, 3] } })
      expect(result).toEqual(mockResponse)
    })
  })

  describe('getRolesByUserId', () => {
    it('should fetch roles by user id', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: [
          { id: 1, roleName: 'Admin', roleCode: 'admin', sortOrder: 1, status: 1 },
        ],
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await userApi.getRolesByUserId(1)

      expect(mockHttp.get).toHaveBeenCalledWith('/api/user/1/roles')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('assignRoles', () => {
    it('should assign roles to user', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      const roleIds = [1, 2, 3]

      mockHttp.post.mockResolvedValue(mockResponse)

      const result = await userApi.assignRoles(1, roleIds)

      expect(mockHttp.post).toHaveBeenCalledWith('/api/user/1/roles', roleIds)
      expect(result).toEqual(mockResponse)
    })
  })

  describe('getUserRoleIds', () => {
    it('should get role ids for user', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: [1, 2, 3],
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await userApi.getUserRoleIds(1)

      expect(mockHttp.get).toHaveBeenCalledWith('/api/user/1/role-ids')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('updatePassword', () => {
    it('should update user password', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      mockHttp.put.mockResolvedValue(mockResponse)

      const result = await userApi.updatePassword('admin', 'newpassword')

      expect(mockHttp.put).toHaveBeenCalledWith('/api/user/updatePassword', null, { params: { userName: 'admin', password: 'newpassword' } })
      expect(result).toEqual(mockResponse)
    })
  })

  describe('resetAdminPassword', () => {
    it('should reset admin password', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      mockHttp.post.mockResolvedValue(mockResponse)

      const result = await userApi.resetAdminPassword()

      expect(mockHttp.post).toHaveBeenCalledWith('/api/user/resetAdminPassword')
      expect(result).toEqual(mockResponse)
    })
  })
})
