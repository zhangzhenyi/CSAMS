/**
 * 测试辅助工具函数
 */

import { vi } from 'vitest'

/**
 * 模拟异步延迟
 */
export const delay = (ms: number) => new Promise(resolve => setTimeout(resolve, ms))

/**
 * 创建模拟的响应数据
 */
export const mockResponse = <T>(data: T, delay = 0): Promise<T> => {
  return new Promise(resolve => {
    if (delay > 0) {
      setTimeout(() => resolve(data), delay)
    } else {
      resolve(data)
    }
  })
}

/**
 * 模拟错误响应
 */
export const mockError = (message: string, code = 500): Promise<Error> => {
  return new Promise((_, reject) => {
    const error = new Error(message) as any
    error.code = code
    reject(error)
  })
}

/**
 * 创建 Pinia 测试实例
 */
export const createPinia = () => {
  const { createTestingPinia } = await import('@pinia/testing')
  return createTestingPinia({
    createSpy: vi.fn
  })
}

/**
 * 清除所有模拟
 */
export const clearAllMocks = () => {
  vi.clearAllMocks()
}

/**
 * 恢复所有模拟
 */
export const restoreAllMocks = () => {
  vi.restoreAllMocks()
}

/**
 * 验证函数被调用次数
 */
export const expectCallCount = (fn: ReturnType<typeof vi.fn>, count: number) => {
  expect(fn).toHaveBeenCalledTimes(count)
}

/**
 * 验证函数被调用时使用的参数
 */
export const expectCalledWith = (fn: ReturnType<typeof vi.fn>, ...args: any[]) => {
  expect(fn).toHaveBeenCalledWith(...args)
}

/**
 * 深度克隆对象（用于测试数据不污染）
 */
export const deepClone = <T>(obj: T): T => {
  return JSON.parse(JSON.stringify(obj))
}

/**
 * 生成随机字符串
 */
export const randomString = (length = 8) => {
  return Math.random().toString(36).substring(2, 2 + length)
}

/**
 * 生成随机数字
 */
export const randomInt = (min = 0, max = 100) => {
  return Math.floor(Math.random() * (max - min + 1)) + min
}

/**
 * 生成随机日期
 */
export const randomDate = (start: Date, end: Date) => {
  return new Date(start.getTime() + Math.random() * (end.getTime() - start.getTime()))
}
