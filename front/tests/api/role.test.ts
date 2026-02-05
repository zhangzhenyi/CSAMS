import { roleApi } from '@/api/role'
import { http } from '@/utils/request'
import { jest } from '@jest/globals'

// Mock http module
jest.mock('@/utils/request', () => ({
  http: {
    get: jest.fn(),
    post: jest.fn(),
    put: jest.fn(),
    delete: jest.fn(),
  },
}))

describe('roleApi', () => {
  const mockHttp = http as jest.Mocked<typeof http>

  beforeEach(() => {
    jest.clearAllMocks()
  })

  describe('page', () => {
    it('should fetch role page with default parameters', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: {
          records: [
            { id: 1, roleName: 'Admin', roleCode: 'admin', sortOrder: 1, status: 1 },
            { id: 2, roleName: 'User', roleCode: 'user', sortOrder: 2, status: 1 },
          ],
          total: 2,
          size: 10,
          current: 1,
        },
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await roleApi.page({})

      expect(mockHttp.get).toHaveBeenCalledWith('/api/role/page', { params: {} })
      expect(result).toEqual(mockResponse)
    })

    it('should fetch role page with custom parameters', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: {
          records: [{ id: 1, roleName: 'Admin', roleCode: 'admin', sortOrder: 1, status: 1 }],
          total: 1,
          size: 20,
          current: 2,
        },
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await roleApi.page({ current: 2, size: 20, roleName: 'Admin' })

      expect(mockHttp.get).toHaveBeenCalledWith('/api/role/page', {
        params: { current: 2, size: 20, roleName: 'Admin' },
      })
      expect(result).toEqual(mockResponse)
    })
  })

  describe('list', () => {
    it('should fetch all roles', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: [
          { id: 1, roleName: 'Admin', roleCode: 'admin', sortOrder: 1, status: 1 },
          { id: 2, roleName: 'User', roleCode: 'user', sortOrder: 2, status: 1 },
        ],
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await roleApi.list()

      expect(mockHttp.get).toHaveBeenCalledWith('/api/role/list')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('getById', () => {
    it('should fetch role by id', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: { id: 1, roleName: 'Admin', roleCode: 'admin', sortOrder: 1, status: 1 },
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await roleApi.getById(1)

      expect(mockHttp.get).toHaveBeenCalledWith('/api/role/1')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('getByRoleCode', () => {
    it('should fetch role by role code', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: { id: 1, roleName: 'Admin', roleCode: 'admin', sortOrder: 1, status: 1 },
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await roleApi.getByRoleCode('admin')

      expect(mockHttp.get).toHaveBeenCalledWith('/api/role/code/admin')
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

      const result = await roleApi.getRolesByUserId(1)

      expect(mockHttp.get).toHaveBeenCalledWith('/api/role/user/1')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('add', () => {
    it('should add new role', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      const newRole = {
        roleName: 'Manager',
        roleCode: 'manager',
        sortOrder: 3,
        status: 1,
      }

      mockHttp.post.mockResolvedValue(mockResponse)

      const result = await roleApi.add(newRole)

      expect(mockHttp.post).toHaveBeenCalledWith('/api/role', newRole)
      expect(result).toEqual(mockResponse)
    })
  })

  describe('update', () => {
    it('should update role', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      const updatedRole = {
        id: 1,
        roleName: 'Admin Updated',
        roleCode: 'admin',
        sortOrder: 1,
        status: 1,
      }

      mockHttp.put.mockResolvedValue(mockResponse)

      const result = await roleApi.update(updatedRole)

      expect(mockHttp.put).toHaveBeenCalledWith('/api/role', updatedRole)
      expect(result).toEqual(mockResponse)
    })
  })

  describe('delete', () => {
    it('should delete role', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      mockHttp.delete.mockResolvedValue(mockResponse)

      const result = await roleApi.delete(1)

      expect(mockHttp.delete).toHaveBeenCalledWith('/api/role/1')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('deleteBatch', () => {
    it('should batch delete roles', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      mockHttp.delete.mockResolvedValue(mockResponse)

      const result = await roleApi.deleteBatch([1, 2, 3])

      expect(mockHttp.delete).toHaveBeenCalledWith('/api/role/batch', { params: { ids: [1, 2, 3] } })
      expect(result).toEqual(mockResponse)
    })
  })

  describe('assignMenus', () => {
    it('should assign menus to role', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      const menuIds = [1, 2, 3]

      mockHttp.post.mockResolvedValue(mockResponse)

      const result = await roleApi.assignMenus(1, menuIds)

      expect(mockHttp.post).toHaveBeenCalledWith('/api/role/1/menus', menuIds)
      expect(result).toEqual(mockResponse)
    })
  })

  describe('getRoleMenuIds', () => {
    it('should get menu ids for role', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: [1, 2, 3],
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await roleApi.getRoleMenuIds(1)

      expect(mockHttp.get).toHaveBeenCalledWith('/api/role/1/menus')
      expect(result).toEqual(mockResponse)
    })
  })
})
