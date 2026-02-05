import { http } from '@/utils/request'
import type { ApiResponse, PageResponse } from '@/types'

export interface Role {
  id: number
  roleName: string
  roleCode: string
  description?: string
  sortOrder: number
  status: number
  createTime?: string
  updateTime?: string
}

export const roleApi = {
  /**
   * 分页查询角色列表
   */
  page(params: { current?: number; size?: number; roleName?: string }): Promise<ApiResponse<PageResponse<Role>>> {
    return http.get('/api/role/page', { params })
  },

  /**
   * 获取所有角色
   */
  list(): Promise<ApiResponse<Role[]>> {
    return http.get('/api/role/list')
  },

  /**
   * 根据ID查询角色
   */
  getById(id: number): Promise<ApiResponse<Role>> {
    return http.get(`/api/role/${id}`)
  },

  /**
   * 根据角色编码查询角色
   */
  getByRoleCode(roleCode: string): Promise<ApiResponse<Role>> {
    return http.get(`/api/role/code/${roleCode}`)
  },

  /**
   * 根据用户ID查询角色列表
   */
  getRolesByUserId(userId: number): Promise<ApiResponse<Role[]>> {
    return http.get(`/api/role/user/${userId}`)
  },

  /**
   * 新增角色
   */
  add(data: Omit<Role, 'id'>): Promise<ApiResponse<void>> {
    return http.post('/api/role', data)
  },

  /**
   * 更新角色
   */
  update(data: Role): Promise<ApiResponse<void>> {
    return http.put('/api/role', data)
  },

  /**
   * 删除角色
   */
  delete(id: number): Promise<ApiResponse<void>> {
    return http.delete(`/api/role/${id}`)
  },

  /**
   * 批量删除角色
   */
  deleteBatch(ids: number[]): Promise<ApiResponse<void>> {
    return http.delete('/api/role/batch', { params: { ids } })
  },

  /**
   * 分配角色菜单权限
   */
  assignMenus(roleId: number, menuIds: number[]): Promise<ApiResponse<void>> {
    return http.post(`/api/role/${roleId}/menus`, menuIds)
  },

  /**
   * 获取角色已分配的菜单ID列表
   */
  getRoleMenuIds(roleId: number): Promise<ApiResponse<number[]>> {
    return http.get(`/api/role/${roleId}/menus`)
  }
}
