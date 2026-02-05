import { http } from '@/utils/request'
import type { ApiResponse, MenuItem } from '@/types'

export interface Menu {
  id: number
  menuName: string
  parentId: number
  menuType: number // 0目录 1菜单 2按钮
  path?: string
  component?: string
  icon?: string
  sortOrder: number
  permission?: string
  status: number
  createTime?: string
  updateTime?: string
}

export const menuApi = {
  /**
   * 获取菜单树
   */
  getTree(): Promise<ApiResponse<MenuItem[]>> {
    return http.get('/api/menu/tree')
  },

  /**
   * 获取所有菜单列表
   */
  list(): Promise<ApiResponse<Menu[]>> {
    return http.get('/api/menu/list')
  },

  /**
   * 根据ID查询菜单
   */
  getById(id: number): Promise<ApiResponse<Menu>> {
    return http.get(`/api/menu/${id}`)
  },

  /**
   * 根据父ID查询子菜单
   */
  getChildren(parentId: number): Promise<ApiResponse<Menu[]>> {
    return http.get(`/api/menu/children/${parentId}`)
  },

  /**
   * 根据角色ID查询菜单
   */
  getMenusByRoleId(roleId: number): Promise<ApiResponse<Menu[]>> {
    return http.get(`/api/menu/role/${roleId}`)
  },

  /**
   * 根据用户ID查询菜单树
   */
  getMenuTreeByUserId(userId: number): Promise<ApiResponse<MenuItem[]>> {
    return http.get(`/api/menu/user/${userId}`)
  },

  /**
   * 新增菜单
   */
  add(data: Omit<Menu, 'id'>): Promise<ApiResponse<void>> {
    return http.post('/api/menu', data)
  },

  /**
   * 更新菜单
   */
  update(data: Menu): Promise<ApiResponse<void>> {
    return http.put('/api/menu', data)
  },

  /**
   * 删除菜单
   */
  delete(id: number): Promise<ApiResponse<void>> {
    return http.delete(`/api/menu/${id}`)
  },

  /**
   * 批量删除菜单
   */
  deleteBatch(ids: number[]): Promise<ApiResponse<void>> {
    return http.delete('/api/menu/batch', { params: { ids } })
  },

  /**
   * 检查路由路径是否存在
   */
  checkPathExists(path: string): Promise<ApiResponse<boolean>> {
    return http.get('/api/menu/check-path', { params: { path } })
  }
}
