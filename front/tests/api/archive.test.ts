import { archiveApi } from '@/api/archive'
import { beforeEach, describe, it, jest, expect } from '@jest/globals'

// Mock http module
const mockGet = jest.fn()
const mockPost = jest.fn()
const mockPut = jest.fn()
const mockDelete = jest.fn()

jest.mock('@/utils/request', () => ({
  http: {
    get: (...args: unknown[]) => mockGet(...args),
    post: (...args: unknown[]) => mockPost(...args),
    put: (...args: unknown[]) => mockPut(...args),
    delete: (...args: unknown[]) => mockDelete(...args)
  }
}))

describe('档案API测试', () => {
  beforeEach(() => {
    mockGet.mockClear()
    mockPost.mockClear()
    mockPut.mockClear()
    mockDelete.mockClear()
    jest.clearAllMocks()
  })

  describe('档案类型API', () => {
    it('应该分页查询档案类型', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: {
          records: [
            { id: 1, typeName: '文书档案', typeCode: 'WS', sortOrder: 1, status: 1 },
            { id: 2, typeName: '科技档案', typeCode: 'KJ', sortOrder: 2, status: 1 }
          ],
          total: 2,
          size: 10,
          current: 1
        }
      }

      mockGet.mockResolvedValue(mockResponse)

      const params = { page: 1, size: 10, typeName: '文书' }
      const response = await archiveApi.type.page(params)

      expect(mockGet).toHaveBeenCalledWith('/api/archiveType/page', { params })
      expect(response.code).toBe(200)
      expect(response.data.records).toHaveLength(2)
      expect(response.data.total).toBe(2)
    })

    it('应该根据ID查询档案类型', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: { id: 1, typeName: '文书档案', typeCode: 'WS', sortOrder: 1, status: 1 }
      }

      mockGet.mockResolvedValue(mockResponse)

      const response = await archiveApi.type.getById(1)

      expect(mockGet).toHaveBeenCalledWith('/api/archiveType/1')
      expect(response.code).toBe(200)
      expect(response.data.id).toBe(1)
    })

    it('应该新增档案类型', async () => {
      const mockResponse = { code: 200, msg: '操作成功', data: null }
      const data = { id: 0, typeName: '新类型', typeCode: 'NEW', sortOrder: 3, status: 1 }

      mockPost.mockResolvedValue(mockResponse)

      const response = await archiveApi.type.add(data)

      expect(mockPost).toHaveBeenCalledWith('/api/archiveType', data)
      expect(response.code).toBe(200)
    })

    it('应该更新档案类型', async () => {
      const mockResponse = { code: 200, msg: '操作成功', data: null }
      const data = { id: 1, typeName: '更新类型', typeCode: 'UPDATE', sortOrder: 1, status: 1 }

      mockPut.mockResolvedValue(mockResponse)

      const response = await archiveApi.type.update(data)

      expect(mockPut).toHaveBeenCalledWith('/api/archiveType', data)
      expect(response.code).toBe(200)
    })

    it('应该删除档案类型', async () => {
      const mockResponse = { code: 200, msg: '操作成功', data: null }

      mockDelete.mockResolvedValue(mockResponse)

      const response = await archiveApi.type.delete(1)

      expect(mockDelete).toHaveBeenCalledWith('/api/archiveType/1')
      expect(response.code).toBe(200)
    })
  })

  describe('案卷管理API', () => {
    it('应该分页查询案卷', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: {
          records: [
            { id: 1, volumeNo: '2024-001', volumeTitle: '测试案卷1', year: '2024', status: 1 },
            { id: 2, volumeNo: '2024-002', volumeTitle: '测试案卷2', year: '2024', status: 1 }
          ],
          total: 2,
          size: 10,
          current: 1
        }
      }

      mockGet.mockResolvedValue(mockResponse)

      const params = { page: 1, size: 10, volumeNo: '2024' }
      const response = await archiveApi.volume.page(params)

      expect(mockGet).toHaveBeenCalledWith('/api/archiveVolume/page', { params })
      expect(response.code).toBe(200)
      expect(response.data.records).toHaveLength(2)
    })

    it('应该根据ID查询案卷', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: { id: 1, volumeNo: '2024-001', volumeTitle: '测试案卷', year: '2024', status: 1 }
      }

      mockGet.mockResolvedValue(mockResponse)

      const response = await archiveApi.volume.getById(1)

      expect(mockGet).toHaveBeenCalledWith('/api/archiveVolume/1')
      expect(response.data.volumeNo).toBe('2024-001')
    })

    it('应该新增案卷', async () => {
      const mockResponse = { code: 200, msg: '操作成功', data: null }
      const data = {
        id: 0,
        volumeNo: '2024-003',
        volumeTitle: '新案卷',
        year: '2024',
        retentionCode: 'Y',
        securityCode: '1',
        typeId: 1,
        section: '测试单位',
        unitProject: '测试项目',
        divisionProject: '分部工程',
        itemProject: '分项工程',
        fileCount: 0,
        pageCount: 0,
        status: 1
      }

      mockPost.mockResolvedValue(mockResponse)

      const response = await archiveApi.volume.add(data)

      expect(mockPost).toHaveBeenCalledWith('/api/archiveVolume', data)
      expect(response.code).toBe(200)
    })

    it('应该更新案卷', async () => {
      const mockResponse = { code: 200, msg: '操作成功', data: null }
      const data = {
        id: 1,
        volumeNo: '2024-001',
        volumeTitle: '更新案卷',
        year: '2024',
        retentionCode: 'Y',
        securityCode: '1',
        typeId: 1,
        section: '测试单位',
        unitProject: '测试项目',
        divisionProject: '分部工程',
        itemProject: '分项工程',
        fileCount: 5,
        pageCount: 100,
        status: 1
      }

      mockPut.mockResolvedValue(mockResponse)

      const response = await archiveApi.volume.update(data)

      expect(mockPut).toHaveBeenCalledWith('/api/archiveVolume', data)
      expect(response.code).toBe(200)
    })

    it('应该删除案卷', async () => {
      const mockResponse = { code: 200, msg: '操作成功', data: null }

      mockDelete.mockResolvedValue(mockResponse)

      const response = await archiveApi.volume.delete(1)

      expect(mockDelete).toHaveBeenCalledWith('/api/archiveVolume/1')
      expect(response.code).toBe(200)
    })

    it('应该生成案卷号', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: { volumeNo: '2024-004' }
      }

      mockGet.mockResolvedValue(mockResponse)

      const response = await archiveApi.volume.generateVolumeNo('2024')

      expect(mockGet).toHaveBeenCalledWith('/api/archiveVolume/generateVolumeNo', { params: { year: '2024' } })
      expect(response.data.volumeNo).toBe('2024-004')
    })

    it('应该获取案卷文件列表', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: [
          { id: 1, volumeId: 1, fileNo: '001', fileTitle: '文件1', fileDate: '2024-01-01', pageCount: 10 },
          { id: 2, volumeId: 1, fileNo: '002', fileTitle: '文件2', fileDate: '2024-01-02', pageCount: 20 }
        ]
      }

      mockGet.mockResolvedValue(mockResponse)

      const response = await archiveApi.volume.getFiles(1)

      expect(mockGet).toHaveBeenCalledWith('/api/archiveVolume/1/files')
      expect(response.data).toHaveLength(2)
    })

    it('应该更新文件顺序', async () => {
      const mockResponse = { code: 200, msg: '操作成功', data: null }

      mockPut.mockResolvedValue(mockResponse)

      const response = await archiveApi.volume.updateFileOrder(1, [2, 1, 3])

      expect(mockPut).toHaveBeenCalledWith('/api/archiveVolume/1/fileOrder', { fileIds: [2, 1, 3] })
      expect(response.code).toBe(200)
    })

    it('应该完成案卷整理', async () => {
      const mockResponse = { code: 200, msg: '操作成功', data: null }

      mockPut.mockResolvedValue(mockResponse)

      const response = await archiveApi.volume.completeOrganization(1)

      expect(mockPut).toHaveBeenCalledWith('/api/archiveVolume/1/completeOrganization')
      expect(response.code).toBe(200)
    })
  })

  describe('文件管理API', () => {
    it('应该根据ID查询文件', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: { id: 1, volumeId: 1, fileNo: '001', fileTitle: '测试文件', fileDate: '2024-01-01', pageCount: 10 }
      }

      mockGet.mockResolvedValue(mockResponse)

      const response = await archiveApi.file.getById(1)

      expect(mockGet).toHaveBeenCalledWith('/api/archiveFile/1')
      expect(response.data.fileNo).toBe('001')
    })

    it('应该新增文件', async () => {
      const mockResponse = { code: 200, msg: '操作成功', data: null }
      const data = {
        id: 0,
        volumeId: 1,
        fileNo: '003',
        fileTitle: '新文件',
        responsible: '张三',
        fileDate: '2024-01-03',
        pageCount: 15,
        pageNo: '1-15',
        fileType: 'PDF',
        storageLocation: '/path/to/file'
      }

      mockPost.mockResolvedValue(mockResponse)

      const response = await archiveApi.file.add(data)

      expect(mockPost).toHaveBeenCalledWith('/api/archiveFile', data)
      expect(response.code).toBe(200)
    })

    it('应该更新文件', async () => {
      const mockResponse = { code: 200, msg: '操作成功', data: null }
      const data = {
        id: 1,
        volumeId: 1,
        fileNo: '001',
        fileTitle: '更新文件',
        responsible: '李四',
        fileDate: '2024-01-01',
        pageCount: 20,
        pageNo: '1-20',
        fileType: 'PDF',
        storageLocation: '/path/to/file'
      }

      mockPut.mockResolvedValue(mockResponse)

      const response = await archiveApi.file.update(data)

      expect(mockPut).toHaveBeenCalledWith('/api/archiveFile', data)
      expect(response.code).toBe(200)
    })

    it('应该删除文件', async () => {
      const mockResponse = { code: 200, msg: '操作成功', data: null }

      mockDelete.mockResolvedValue(mockResponse)

      const response = await archiveApi.file.delete(1)

      expect(mockDelete).toHaveBeenCalledWith('/api/archiveFile/1')
      expect(response.code).toBe(200)
    })
  })
})
