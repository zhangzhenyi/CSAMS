import { deptApi } from '@/api/dept'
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

describe('deptApi', () => {
  const mockHttp = http as jest.Mocked<typeof http>

  beforeEach(() => {
    jest.clearAllMocks()
  })

  describe('getTree', () => {
    it('should fetch department tree', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: [
          {
            id: 1,
            deptName: '总公司',
            deptCode: 'D001',
            parentId: 0,
            sortOrder: 1,
            status: 1,
            children: [
              { id: 2, deptName: '技术部', deptCode: 'D002', parentId: 1, sortOrder: 1, status: 1 },
              { id: 3, deptName: '市场部', deptCode: 'D003', parentId: 1, sortOrder: 2, status: 1 },
            ],
          },
        ],
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await deptApi.getTree()

      expect(mockHttp.get).toHaveBeenCalledWith('/api/dept/tree')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('list', () => {
    it('should fetch all departments', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: [
          { id: 1, deptName: '总公司', deptCode: 'D001', parentId: 0, sortOrder: 1, status: 1 },
          { id: 2, deptName: '技术部', deptCode: 'D002', parentId: 1, sortOrder: 1, status: 1 },
          { id: 3, deptName: '市场部', deptCode: 'D003', parentId: 1, sortOrder: 2, status: 1 },
        ],
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await deptApi.list()

      expect(mockHttp.get).toHaveBeenCalledWith('/api/dept/list')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('getById', () => {
    it('should fetch department by id', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: { id: 1, deptName: '总公司', deptCode: 'D001', parentId: 0, sortOrder: 1, status: 1 },
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await deptApi.getById(1)

      expect(mockHttp.get).toHaveBeenCalledWith('/api/dept/1')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('getChildren', () => {
    it('should fetch children departments by parent id', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: [
          { id: 2, deptName: '技术部', deptCode: 'D002', parentId: 1, sortOrder: 1, status: 1 },
          { id: 3, deptName: '市场部', deptCode: 'D003', parentId: 1, sortOrder: 2, status: 1 },
        ],
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await deptApi.getChildren(1)

      expect(mockHttp.get).toHaveBeenCalledWith('/api/dept/children/1')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('getByDeptCode', () => {
    it('should fetch department by dept code', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: { id: 1, deptName: '总公司', deptCode: 'D001', parentId: 0, sortOrder: 1, status: 1 },
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await deptApi.getByDeptCode('D001')

      expect(mockHttp.get).toHaveBeenCalledWith('/api/dept/code/D001')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('add', () => {
    it('should add new department', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      const newDept = {
        deptName: '人事部',
        deptCode: 'D004',
        parentId: 1,
        sortOrder: 3,
        status: 1,
      }

      mockHttp.post.mockResolvedValue(mockResponse)

      const result = await deptApi.add(newDept)

      expect(mockHttp.post).toHaveBeenCalledWith('/api/dept', newDept)
      expect(result).toEqual(mockResponse)
    })
  })

  describe('update', () => {
    it('should update department', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      const updatedDept = {
        id: 1,
        deptName: '总公司 Updated',
        deptCode: 'D001',
        parentId: 0,
        sortOrder: 1,
        status: 1,
      }

      mockHttp.put.mockResolvedValue(mockResponse)

      const result = await deptApi.update(updatedDept)

      expect(mockHttp.put).toHaveBeenCalledWith('/api/dept', updatedDept)
      expect(result).toEqual(mockResponse)
    })
  })

  describe('delete', () => {
    it('should delete department', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      mockHttp.delete.mockResolvedValue(mockResponse)

      const result = await deptApi.delete(1)

      expect(mockHttp.delete).toHaveBeenCalledWith('/api/dept/1')
      expect(result).toEqual(mockResponse)
    })
  })

  describe('deleteBatch', () => {
    it('should batch delete departments', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: null,
      }

      mockHttp.delete.mockResolvedValue(mockResponse)

      const result = await deptApi.deleteBatch([1, 2, 3])

      expect(mockHttp.delete).toHaveBeenCalledWith('/api/dept/batch', { params: { ids: [1, 2, 3] } })
      expect(result).toEqual(mockResponse)
    })
  })

  describe('checkDeptCodeExists', () => {
    it('should check if dept code exists', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: true,
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await deptApi.checkDeptCodeExists('D001')

      expect(mockHttp.get).toHaveBeenCalledWith('/api/dept/check-code', { params: { deptCode: 'D001' } })
      expect(result).toEqual(mockResponse)
    })

    it('should return false for non-existing dept code', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: false,
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await deptApi.checkDeptCodeExists('D999')

      expect(mockHttp.get).toHaveBeenCalledWith('/api/dept/check-code', { params: { deptCode: 'D999' } })
      expect(result).toEqual(mockResponse)
    })
  })

  describe('hasChildren', () => {
    it('should check if department has children', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: true,
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await deptApi.hasChildren(1)

      expect(mockHttp.get).toHaveBeenCalledWith('/api/dept/has-children/1')
      expect(result).toEqual(mockResponse)
    })

    it('should return false when department has no children', async () => {
      const mockResponse = {
        code: 200,
        msg: 'success',
        data: false,
      }

      mockHttp.get.mockResolvedValue(mockResponse)

      const result = await deptApi.hasChildren(2)

      expect(mockHttp.get).toHaveBeenCalledWith('/api/dept/has-children/2')
      expect(result).toEqual(mockResponse)
    })
  })
})
