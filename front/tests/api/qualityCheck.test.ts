import { qualityCheckApi } from '@/api/qualityCheck'
import { jest } from '@jest/globals'

// Mock http module
const mockGet = jest.fn()
const mockPost = jest.fn()

jest.mock('@/utils/request', () => ({
  http: {
    get: (...args: any[]) => mockGet(...args),
    post: (...args: any[]) => mockPost(...args)
  }
}))

describe('质量检查API测试', () => {
  beforeEach(() => {
    mockGet.mockClear()
    mockPost.mockClear()
    jest.clearAllMocks()
  })

  describe('真实性检测', () => {
    it('应该成功执行真实性检测', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: {
          id: 1,
          fileId: 100,
          checkType: 1,
          checkStatus: 1,
          checkResult: '文件真实性检测通过',
          checkTime: '2024-01-15 10:30:00'
        }
      }

      mockPost.mockResolvedValue(mockResponse)

      const response = await qualityCheckApi.authenticity(100)

      expect(mockPost).toHaveBeenCalledWith('/api/qualityCheck/authenticity', { fileId: 100 })
      expect(response.code).toBe(200)
      expect(response.data.checkType).toBe(1)
      expect(response.data.checkStatus).toBe(1)
    })

    it('应该处理检测失败的情况', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: {
          id: 2,
          fileId: 101,
          checkType: 1,
          checkStatus: 2,
          checkResult: '文件真实性检测未通过',
          failReason: '文件哈希值不匹配',
          checkTime: '2024-01-15 10:35:00'
        }
      }

      mockPost.mockResolvedValue(mockResponse)

      const response = await qualityCheckApi.authenticity(101)

      expect(response.data.checkStatus).toBe(2)
      expect(response.data.failReason).toBe('文件哈希值不匹配')
    })

    it('应该处理文件不存在的情况', async () => {
      const mockResponse = {
        code: 2001,
        msg: '文件不存在',
        data: null
      }

      mockPost.mockResolvedValue(mockResponse)

      const response = await qualityCheckApi.authenticity(999)

      expect(response.code).toBe(2001)
      expect(response.msg).toBe('文件不存在')
    })
  })

  describe('完整性检测', () => {
    it('应该成功执行完整性检测', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: {
          id: 3,
          fileId: 100,
          checkType: 2,
          checkStatus: 1,
          checkResult: '文件完整性检测通过',
          checkTime: '2024-01-15 10:40:00'
        }
      }

      mockPost.mockResolvedValue(mockResponse)

      const response = await qualityCheckApi.integrity(100)

      expect(mockPost).toHaveBeenCalledWith('/api/qualityCheck/integrity', { fileId: 100 })
      expect(response.data.checkType).toBe(2)
      expect(response.data.checkStatus).toBe(1)
    })

    it('应该检测文件损坏', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: {
          id: 4,
          fileId: 102,
          checkType: 2,
          checkStatus: 2,
          checkResult: '文件完整性检测未通过',
          failReason: '文件内容损坏，存在数据丢失',
          checkTime: '2024-01-15 10:45:00'
        }
      }

      mockPost.mockResolvedValue(mockResponse)

      const response = await qualityCheckApi.integrity(102)

      expect(response.data.checkStatus).toBe(2)
      expect(response.data.failReason).toContain('损坏')
    })
  })

  describe('可用性检测', () => {
    it('应该成功执行可用性检测', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: {
          id: 5,
          fileId: 100,
          checkType: 3,
          checkStatus: 1,
          checkResult: '文件可用性检测通过，格式正确',
          checkTime: '2024-01-15 10:50:00'
        }
      }

      mockPost.mockResolvedValue(mockResponse)

      const response = await qualityCheckApi.usability(100)

      expect(mockPost).toHaveBeenCalledWith('/api/qualityCheck/usability', { fileId: 100 })
      expect(response.data.checkType).toBe(3)
      expect(response.data.checkStatus).toBe(1)
    })

    it('应该检测格式不支持', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: {
          id: 6,
          fileId: 103,
          checkType: 3,
          checkStatus: 2,
          checkResult: '文件可用性检测未通过',
          failReason: '文件格式不支持打开',
          checkTime: '2024-01-15 10:55:00'
        }
      }

      mockPost.mockResolvedValue(mockResponse)

      const response = await qualityCheckApi.usability(103)

      expect(response.data.checkStatus).toBe(2)
    })
  })

  describe('安全性检测', () => {
    it('应该成功执行安全性检测', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: {
          id: 7,
          fileId: 100,
          checkType: 4,
          checkStatus: 1,
          checkResult: '文件安全性检测通过，无病毒',
          checkTime: '2024-01-15 11:00:00'
        }
      }

      mockPost.mockResolvedValue(mockResponse)

      const response = await qualityCheckApi.security(100)

      expect(mockPost).toHaveBeenCalledWith('/api/qualityCheck/security', { fileId: 100 })
      expect(response.data.checkType).toBe(4)
      expect(response.data.checkStatus).toBe(1)
    })

    it('应该检测病毒风险', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: {
          id: 8,
          fileId: 104,
          checkType: 4,
          checkStatus: 2,
          checkResult: '文件安全性检测未通过',
          failReason: '检测到恶意代码',
          checkTime: '2024-01-15 11:05:00'
        }
      }

      mockPost.mockResolvedValue(mockResponse)

      const response = await qualityCheckApi.security(104)

      expect(response.data.checkStatus).toBe(2)
      expect(response.data.failReason).toContain('恶意')
    })
  })

  describe('执行全部检测', () => {
    it('应该成功执行所有检测类型', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: [
          {
            id: 9,
            fileId: 100,
            checkType: 1,
            checkStatus: 1,
            checkResult: '真实性检测通过',
            checkTime: '2024-01-15 11:10:00'
          },
          {
            id: 10,
            fileId: 100,
            checkType: 2,
            checkStatus: 1,
            checkResult: '完整性检测通过',
            checkTime: '2024-01-15 11:10:05'
          },
          {
            id: 11,
            fileId: 100,
            checkType: 3,
            checkStatus: 1,
            checkResult: '可用性检测通过',
            checkTime: '2024-01-15 11:10:10'
          },
          {
            id: 12,
            fileId: 100,
            checkType: 4,
            checkStatus: 1,
            checkResult: '安全性检测通过',
            checkTime: '2024-01-15 11:10:15'
          }
        ]
      }

      mockPost.mockResolvedValue(mockResponse)

      const response = await qualityCheckApi.checkAll(100)

      expect(mockPost).toHaveBeenCalledWith('/api/qualityCheck/checkAll', { fileId: 100 })
      expect(response.data).toHaveLength(4)
      expect(response.data.every(r => r.checkStatus === 1)).toBe(true)
    })

    it('应该返回部分检测失败的结果', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: [
          {
            id: 13,
            fileId: 105,
            checkType: 1,
            checkStatus: 1,
            checkResult: '真实性检测通过',
            checkTime: '2024-01-15 11:15:00'
          },
          {
            id: 14,
            fileId: 105,
            checkType: 2,
            checkStatus: 2,
            checkResult: '完整性检测未通过',
            failReason: '文件损坏',
            checkTime: '2024-01-15 11:15:05'
          },
          {
            id: 15,
            fileId: 105,
            checkType: 3,
            checkStatus: 1,
            checkResult: '可用性检测通过',
            checkTime: '2024-01-15 11:15:10'
          },
          {
            id: 16,
            fileId: 105,
            checkType: 4,
            checkStatus: 1,
            checkResult: '安全性检测通过',
            checkTime: '2024-01-15 11:15:15'
          }
        ]
      }

      mockPost.mockResolvedValue(mockResponse)

      const response = await qualityCheckApi.checkAll(105)

      expect(response.data).toHaveLength(4)
      expect(response.data.filter(r => r.checkStatus === 2)).toHaveLength(1)
    })
  })

  describe('获取检测历史', () => {
    it('应该分页获取检测历史', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: {
          records: [
            {
              id: 1,
              fileId: 100,
              checkType: 1,
              checkStatus: 1,
              checkResult: '真实性检测通过',
              checkTime: '2024-01-15 10:30:00'
            },
            {
              id: 2,
              fileId: 100,
              checkType: 2,
              checkStatus: 1,
              checkResult: '完整性检测通过',
              checkTime: '2024-01-15 10:35:00'
            }
          ],
          total: 2,
          size: 10,
          current: 1
        }
      }

      mockGet.mockResolvedValue(mockResponse)

      const params = { page: 1, size: 10 }
      const response = await qualityCheckApi.getHistory(100, params)

      expect(mockGet).toHaveBeenCalledWith('/api/qualityCheck/history/100', { params })
      expect(response.data.records).toHaveLength(2)
      expect(response.data.total).toBe(2)
    })

    it('应该支持按页码查询', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: {
          records: [],
          total: 25,
          size: 10,
          current: 3
        }
      }

      mockGet.mockResolvedValue(mockResponse)

      const params = { page: 3, size: 10 }
      const response = await qualityCheckApi.getHistory(100, params)

      expect(response.data.current).toBe(3)
      expect(response.data.total).toBe(25)
    })
  })

  describe('获取检测报告', () => {
    it('应该获取指定报告的详情', async () => {
      const mockResponse = {
        code: 200,
        msg: '操作成功',
        data: {
          id: 1,
          fileId: 100,
          checkType: 1,
          checkStatus: 1,
          checkResult: '真实性检测通过',
          checkTime: '2024-01-15 10:30:00',
          createTime: '2024-01-15 10:30:00'
        }
      }

      mockGet.mockResolvedValue(mockResponse)

      const response = await qualityCheckApi.getReport(1)

      expect(mockGet).toHaveBeenCalledWith('/api/qualityCheck/report/1')
      expect(response.data.id).toBe(1)
      expect(response.data.checkType).toBe(1)
    })

    it('应该处理报告不存在的情况', async () => {
      const mockResponse = {
        code: 2002,
        msg: '检测报告不存在',
        data: null
      }

      mockGet.mockResolvedValue(mockResponse)

      const response = await qualityCheckApi.getReport(999)

      expect(response.code).toBe(2002)
      expect(response.msg).toBe('检测报告不存在')
    })
  })
})
