/**
 * 质量检查相关API
 */
import { http } from '@/utils/request'
import type { ApiResponse, PageResponse, PageRequest } from '@/types'

export interface QualityCheckResult {
  id: number
  fileId: number
  checkType: number
  checkStatus: number
  checkResult: string
  failReason?: string
  checkTime: string
  createTime?: string
}

export const qualityCheckApi = {
  // 真实性检测
  authenticity(fileId: number): Promise<ApiResponse<QualityCheckResult>> {
    return http.post('/api/qualityCheck/authenticity', { fileId })
  },
  // 完整性检测
  integrity(fileId: number): Promise<ApiResponse<QualityCheckResult>> {
    return http.post('/api/qualityCheck/integrity', { fileId })
  },
  // 可用性检测
  usability(fileId: number): Promise<ApiResponse<QualityCheckResult>> {
    return http.post('/api/qualityCheck/usability', { fileId })
  },
  // 安全性检测
  security(fileId: number): Promise<ApiResponse<QualityCheckResult>> {
    return http.post('/api/qualityCheck/security', { fileId })
  },
  // 执行全部检测
  checkAll(fileId: number): Promise<ApiResponse<QualityCheckResult[]>> {
    return http.post('/api/qualityCheck/checkAll', { fileId })
  },
  // 获取检测历史
  getHistory(fileId: number, params: PageRequest): Promise<ApiResponse<PageResponse<QualityCheckResult>>> {
    return http.get(`/api/qualityCheck/history/${fileId}`, { params })
  },
  // 获取检测报告
  getReport(reportId: number): Promise<ApiResponse<QualityCheckResult>> {
    return http.get(`/api/qualityCheck/report/${reportId}`)
  }
}
