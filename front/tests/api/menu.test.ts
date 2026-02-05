import { menuApi } from '@/api/menu'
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

describe('menuApi', () => {
  const mockHttp = http as jest.Mocked<typeof http>

  beforeEach(() => {
    jest.clearAllMocks()
  })

  describe('getTree', () => {
    it('should fetch menu tree', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: [
          {
            id: 1,
            menuName: '系统管理',
            path: '/system',
            icon: 'Setting',
            children: [
              { id: 2, menuName: '用户管理', path: '/system/user', icon: 'User' },
              { id: 3, menuName: '角色管理', path: '/system/role', icon: 'UserFilled' },
            ],
          },
        ],
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await menuApi.getTree()

      expect(mockHttp.get).toHaveBeenCalledWith('/api/menu/tree')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('list', () => {
    it('should fetch all menus', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: [
          { id: 1, menuName: '系统管理', parentId: 0, menuType: 0, path: '/system', icon: 'Setting', sortOrder: 1, status: 1 },
          { id: 2, menuName: '用户管理', parentId: 1, menuType: 1, path: '/system/user', icon: 'User', sortOrder: 1, status: 1 },
          { id: 3, menuName: '角色管理', parentId: 1, menuType: 1, path: '/system/role', icon: 'UserFilled', sortOrder: 2, status: 1 },
        ],
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await menuApi.list()

      expect(mockHttp.get).toHaveBeenCalledWith('/api/menu/list')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('getById', () => {
    it('should fetch menu by id', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: { id: 1, menuName: '系统管理', parentId: 0, menuType: 0, path: '/system', icon: 'Setting', sortOrder: 1, status: 1 },
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await menuApi.getById(1)

      expect(mockHttp.get).toHaveBeenCalledWith('/api/menu/1')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('getChildren', () => {
    it('should fetch children menus by parent id', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: [
          { id: 2, menuName: '用户管理', parentId: 1, menuType: 1, path: '/system/user', icon: 'User', sortOrder: 1, status: 1 },
          { id: 3, menuName: '角色管理', parentId: 1, menuType: 1, path: '/system/role', icon: 'UserFilled', sortOrder: 2, status: 1 },
        ],
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await menuApi.getChildren(1)

      expect(mockHttp.get).toHaveBeenCalledWith('/api/menu/children/1')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('getMenusByRoleId', () => {
    it('should fetch menus by role id', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: [
          { id: 1, menuName: '系统管理', parentId: 0, menuType: 0, path: '/system', icon: 'Setting', sortOrder: 1, status: 1 },
          { id: 2, menuName: '用户管理', parentId: 1, menuType: 1, path: '/system/user', icon: 'User', sortOrder: 1, status: 1 },
        ],
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await menuApi.getMenusByRoleId(1)

      expect(mockHttp.get).toHaveBeenCalledWith('/api/menu/role/1')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('getMenuTreeByUserId', () => {
    it('should fetch menu tree by user id', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: [
          {
            id: 1,
            menuName: '系统管理',
            path: '/system',
            icon: 'Setting',
            children: [
              { id: 2, menuName: '用户管理', path: '/system/user', icon: 'User' },
            ],
          },
        ],
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await menuApi.getMenuTreeByUserId(1)

      expect(mockHttp.get).toHaveBeenCalledWith('/api/menu/user/1')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('add', () => {
    it('should add new menu', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      const newMenu = {
        menuName: '部门管理',
        parentId: 1,
        menuType: 1,
        path: '/system/dept',
        icon: 'OfficeBuilding',
        sortOrder: 3,
        status: 1,
      }

      mockHttp.post.mockResolvedValue(mockResponse)

      const result = await menuApi.add(newMenu)

      expect(mockHttp.post).toHaveBeenCalledWith('/api/menu', newMenu)
      expect(result).toEqual(mockResponse)
    })
  })

  describe('update', () => {
    it('should update menu', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      const updatedMenu = {
        id: 1,
        menuName: '系统管理 Updated',
        parentId: 0,
        menuType: 0,
        path: '/system',
        icon: 'Setting',
        sortOrder: 1,
        status: 1,
      }

      mockHttp.put.mockResolvedValue(mockResponse)

      const result = await menuApi.update(updatedMenu)

      expect(mockHttp.put).toHaveBeenCalledWith('/api/menu', updatedMenu)
      expect(result).toEqual(mockResponse)
    })
  })

  describe('delete', () => {
    it('should delete menu', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      mockHttp.delete.mockResolvedValue(mockResponse)

      const result = await menuApi.delete(1)

      expect(mockHttp.delete).toHaveBeenCalledWith('/api/menu/1')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('deleteBatch', () => {
    it('should batch delete menus', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      mockHttp.delete.mockResolvedValue(mockResponse)

      const result = await menuApi.deleteBatch([1, 2, 3])

      expect(mockHttp.delete).toHaveBeenCalledWith('/api/menu/batch', { params: { ids: [1, 2, 3] } })
      expect(result).toEqual(mockResponse)
    })
  })

  describe('checkPathExists', () => {
    it('should check if path exists', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: true,
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await menuApi.checkPathExists('/system/user')

      expect(mockHttp.get).toHaveBeenCalledWith('/api/menu/check-path', { params: { path: '/system/user' } })
      expect(result).toEqual(mockResponse)
    })

    it('should return false for non-existing path', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: false,
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await menuApi.checkPathExists('/not/exists')

      expect(mockHttp.get).toHaveBeenCalledWith('/api/menu/check-path', { params: { path: '/not/exists' } })
      expect(result).toEqual(mockResponse)
    })
  })
})
