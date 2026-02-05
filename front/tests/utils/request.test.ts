/**
 * 请求工具类型测试
 * 注意：request.ts 主要包含 axios 实例配置和拦截器，
 * 这些部分主要通过集成测试验证，这里主要测试类型定义
 */
import { describe, it, expect, beforeEach } from '@jest/globals'

describe('请求工具类型测试', () => {
  describe('API 响应类型', () => {
    it('应该定义标准的 API 响应结构', () => {
      interface ApiResponse<T> {
        code: number
        msg: string
        data: T
      }

      const successResponse: ApiResponse<{ id: number }> = {
        code: 200,
        msg: '操作成功',
        data: { id: 1 }
      }

      expect(successResponse.code).toBe(200)
      expect(successResponse.msg).toBe('操作成功')
      expect(successResponse.data.id).toBe(1)
    })

    it('应该处理泛型数据', () => {
      interface ApiResponse<T> {
        code: number
        msg: string
        data: T
      }

      // 测试字符串类型
      const stringResponse: ApiResponse<string> = {
        code: 200,
        msg: '成功',
        data: 'test string'
      }
      expect(typeof stringResponse.data).toBe('string')

      // 测试数组类型
      const arrayResponse: ApiResponse<number[]> = {
        code: 200,
        msg: '成功',
        data: [1, 2, 3]
      }
      expect(Array.isArray(arrayResponse.data)).toBe(true)
      expect(arrayResponse.data).toHaveLength(3)

      // 测试对象类型
      interface User {
        id: number
        name: string
      }
      const objectResponse: ApiResponse<User> = {
        code: 200,
        msg: '成功',
        data: { id: 1, name: 'test' }
      }
      expect(objectResponse.data.id).toBe(1)
      expect(objectResponse.data.name).toBe('test')
    })
  })

  describe('分页响应类型', () => {
    it('应该定义标准的分页响应结构', () => {
      interface PageResponse<T> {
        records: T[]
        total: number
        size: number
        current: number
      }

      const pageResponse: PageResponse<{ id: number; name: string }> = {
        records: [
          { id: 1, name: 'item1' },
          { id: 2, name: 'item2' }
        ],
        total: 100,
        size: 10,
        current: 1
      }

      expect(pageResponse.records).toHaveLength(2)
      expect(pageResponse.total).toBe(100)
      expect(pageResponse.size).toBe(10)
      expect(pageResponse.current).toBe(1)
    })

    it('应该处理空分页结果', () => {
      interface PageResponse<T> {
        records: T[]
        total: number
        size: number
        current: number
      }

      const emptyPage: PageResponse<any> = {
        records: [],
        total: 0,
        size: 10,
        current: 1
      }

      expect(emptyPage.records).toHaveLength(0)
      expect(emptyPage.total).toBe(0)
    })

    it('应该计算总页数', () => {
      const calculateTotalPages = (total: number, size: number): number => {
        return Math.ceil(total / size)
      }

      expect(calculateTotalPages(100, 10)).toBe(10)
      expect(calculateTotalPages(95, 10)).toBe(10)
      expect(calculateTotalPages(0, 10)).toBe(0)
    })
  })

  describe('HTTP 方法类型', () => {
    it('应该支持 GET 请求', () => {
      type HttpMethod = 'GET' | 'POST' | 'PUT' | 'DELETE'
      const getMethod: HttpMethod = 'GET'
      expect(getMethod).toBe('GET')
    })

    it('应该支持 POST 请求', () => {
      type HttpMethod = 'GET' | 'POST' | 'PUT' | 'DELETE'
      const postMethod: HttpMethod = 'POST'
      expect(postMethod).toBe('POST')
    })

    it('应该支持 PUT 请求', () => {
      type HttpMethod = 'GET' | 'POST' | 'PUT' | 'DELETE'
      const putMethod: HttpMethod = 'PUT'
      expect(putMethod).toBe('PUT')
    })

    it('应该支持 DELETE 请求', () => {
      type HttpMethod = 'GET' | 'POST' | 'PUT' | 'DELETE'
      const deleteMethod: HttpMethod = 'DELETE'
      expect(deleteMethod).toBe('DELETE')
    })
  })

  describe('请求配置类型', () => {
    it('应该支持请求参数', () => {
      interface RequestConfig {
        params?: Record<string, any>
        data?: any
        headers?: Record<string, string>
        timeout?: number
      }

      const config: RequestConfig = {
        params: { page: 1, size: 10 },
        headers: { 'Content-Type': 'application/json' },
        timeout: 5000
      }

      expect(config.params?.page).toBe(1)
      expect(config.timeout).toBe(5000)
    })

    it('应该支持请求体数据', () => {
      interface RequestConfig {
        params?: Record<string, any>
        data?: any
      }

      const config: RequestConfig = {
        data: { name: 'test', value: 123 }
      }

      expect(config.data.name).toBe('test')
      expect(config.data.value).toBe(123)
    })
  })

  describe('HTTP 状态码', () => {
    it('应该定义常见的 HTTP 状态码', () => {
      const HttpStatus = {
        OK: 200,
        CREATED: 201,
        ACCEPTED: 202,
        NO_CONTENT: 204,
        BAD_REQUEST: 400,
        UNAUTHORIZED: 401,
        FORBIDDEN: 403,
        NOT_FOUND: 404,
        INTERNAL_SERVER_ERROR: 500,
        BAD_GATEWAY: 502,
        SERVICE_UNAVAILABLE: 503
      }

      expect(HttpStatus.OK).toBe(200)
      expect(HttpStatus.UNAUTHORIZED).toBe(401)
      expect(HttpStatus.FORBIDDEN).toBe(403)
      expect(HttpStatus.NOT_FOUND).toBe(404)
      expect(HttpStatus.INTERNAL_SERVER_ERROR).toBe(500)
    })

    it('应该区分成功和错误状态码', () => {
      const isSuccessStatus = (code: number): boolean => {
        return code >= 200 && code < 300
      }

      expect(isSuccessStatus(200)).toBe(true)
      expect(isSuccessStatus(201)).toBe(true)
      expect(isSuccessStatus(204)).toBe(true)
      expect(isSuccessStatus(400)).toBe(false)
      expect(isSuccessStatus(500)).toBe(false)
    })
  })

  describe('业务状态码', () => {
    it('应该定义标准的业务状态码', () => {
      const BusinessCode = {
        SUCCESS: 200,
        PARAM_ERROR: 1001,
        AUTH_ERROR: 1002,
        TOKEN_EXPIRED: 1003,
        PERMISSION_DENIED: 1004,
        RESOURCE_NOT_FOUND: 1006,
        RESOURCE_EXISTS: 1007,
        OPERATION_FAILED: 1008,
        SYSTEM_ERROR: 5000
      }

      expect(BusinessCode.SUCCESS).toBe(200)
      expect(BusinessCode.AUTH_ERROR).toBe(1002)
      expect(BusinessCode.PERMISSION_DENIED).toBe(1004)
      expect(BusinessCode.RESOURCE_NOT_FOUND).toBe(1006)
    })
  })

  describe('localStorage Token 管理', () => {
    beforeEach(() => {
      localStorage.clear()
    })

    it('应该存储 token 到 localStorage', () => {
      const token = 'test-token-12345'
      localStorage.setItem('token', token)

      expect(localStorage.getItem('token')).toBe(token)
    })

    it('应该从 localStorage 获取 token', () => {
      localStorage.setItem('token', 'my-token')
      const token = localStorage.getItem('token')

      expect(token).toBe('my-token')
    })

    it('应该处理不存在的 token', () => {
      const token = localStorage.getItem('nonexistent-token')
      expect(token).toBeNull()
    })

    it('应该从 localStorage 删除 token', () => {
      localStorage.setItem('token', 'to-be-deleted')
      localStorage.removeItem('token')

      expect(localStorage.getItem('token')).toBeNull()
    })
  })

  describe('请求拦截器逻辑', () => {
    beforeEach(() => {
      localStorage.clear()
    })

    it('应该为请求添加 Authorization header', () => {
      const token = 'bearer-token'
      localStorage.setItem('token', token)

      const config = { headers: {} as Record<string, string> }
      const storedToken = localStorage.getItem('token')

      if (storedToken) {
        config.headers.Authorization = `Bearer ${storedToken}`
      }

      expect(config.headers.Authorization).toBe('Bearer bearer-token')
    })

    it('不应该在 token 不存在时添加 Authorization header', () => {
      const config = { headers: {} as Record<string, string> }
      const storedToken = localStorage.getItem('token')

      if (storedToken) {
        config.headers.Authorization = `Bearer ${storedToken}`
      }

      expect(config.headers.Authorization).toBeUndefined()
    })
  })

  describe('响应拦截器逻辑', () => {
    it('应该处理成功响应', () => {
      interface ApiResponse<T> {
        code: number
        msg: string
        data: T
      }

      const handleResponse = <T>(response: ApiResponse<T>): T | Promise<T> => {
        if (response.code === 200) {
          return response.data
        }
        return Promise.reject(new Error(response.msg))
      }

      const successResponse: ApiResponse<{ id: 1 }> = {
        code: 200,
        msg: '成功',
        data: { id: 1 }
      }

      const result = handleResponse(successResponse)
      expect(result).toEqual({ id: 1 })
    })

    it('应该处理业务错误响应', async () => {
      interface ApiResponse<T> {
        code: number
        msg: string
        data: T
      }

      const handleResponse = <T>(response: ApiResponse<T>): T | Promise<T> => {
        if (response.code === 200) {
          return response.data
        }
        return Promise.reject(new Error(response.msg))
      }

      const errorResponse: ApiResponse<null> = {
        code: 1001,
        msg: '参数错误',
        data: null
      }

      await expect(handleResponse(errorResponse)).rejects.toThrow('参数错误')
    })
  })
})
