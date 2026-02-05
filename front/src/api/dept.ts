import { http } from '@/utils/request'
import type { ApiResponse } from '@/types'

export interface Dept {
  id: number
  deptName: string
  parentId: number
  deptCode: string
  sortOrder: number
  leader?: string
  phone?: string
  status: number
  createTime?: string
  updateTime?: string
}

export const deptApi = {
  /**
   * 获取部门树
   */
  getTree(): Promise<ApiResponse<Dept[]>> {
    return http.get('/api/dept/tree')
  },

  /**
   * 获取所有部门列表
   */
  list(): Promise<ApiResponse<Dept[]>> {
    return http.get('/api/dept/list')
  },

  /**
   * 根据ID查询部门
   */
  getById(id: number): Promise<ApiResponse<Dept>> {
    return http.get(`/api/dept/${id}`)
  },

  /**
   * 根据父ID查询子部门
   */
  getChildren(parentId: number): Promise<ApiResponse<Dept[]>> {
    return http.get(`/api/dept/children/${parentId}`)
  },

  /**
   * 根据部门编码查询部门
   */
  getByDeptCode(deptCode: string): Promise<ApiResponse<Dept>> {
    return http.get(`/api/dept/code/${deptCode}`)
  },

  /**
   * 新增部门
   */
  add(data: Omit<Dept, 'id'>): Promise<ApiResponse<void>> {
    return http.post('/api/dept', data)
  },

  /**
   * 更新部门
   */
  update(data: Dept): Promise<ApiResponse<void>> {
    return http.put('/api/dept', data)
  },

  /**
   * 删除部门
   */
  delete(id: number): Promise<ApiResponse<void>> {
    return http.delete(`/api/dept/${id}`)
  },

  /**
   * 批量删除部门
   */
  deleteBatch(ids: number[]): Promise<ApiResponse<void>> {
    return http.delete('/api/dept/batch', { params: { ids } })
  },

  /**
   * 检查部门编码是否存在
   */
  checkDeptCodeExists(deptCode: string): Promise<ApiResponse<boolean>> {
    return http.get('/api/dept/check-code', { params: { deptCode } })
  },

  /**
   * 检查部门是否有子部门
   */
  hasChildren(id: number): Promise<ApiResponse<boolean>> {
    return http.get(`/api/dept/has-children/${id}`)
  }
}
