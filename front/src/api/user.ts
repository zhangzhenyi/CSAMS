import { http } from '@/utils/request'
import type { ApiResponse, PageResponse } from '@/types'
import type { Role } from './role'

export interface User {
  id: number
  userName: string
  realName: string
  password?: string
  phone?: string
  email?: string
  deptId?: number
  position?: string
  status: number
  lastLoginTime?: string
  lastLoginIp?: string
  loginCount?: number
  isLocked?: number
  lockTime?: string
  remark?: string
  createTime?: string
  updateTime?: string
}

export const userApi = {
  /**
   * 分页查询用户列表
   */
  page(params: { current?: number; size?: number; userName?: string; realName?: string }): Promise<ApiResponse<PageResponse<User>>> {
    return http.get('/api/user/page', { params })
  },

  /**
   * 根据ID查询用户
   */
  getById(id: number): Promise<ApiResponse<User>> {
    return http.get(`/api/user/${id}`)
  },

  /**
   * 根据用户名查询用户
   */
  getByUserName(userName: string): Promise<ApiResponse<User>> {
    return http.get(`/api/user/username/${userName}`)
  },

  /**
   * 新增用户
   */
  add(data: Omit<User, 'id'>): Promise<ApiResponse<void>> {
    return http.post('/api/user', data)
  },

  /**
   * 更新用户
   */
  update(data: User): Promise<ApiResponse<void>> {
    return http.put('/api/user', data)
  },

  /**
   * 删除用户
   */
  delete(id: number): Promise<ApiResponse<void>> {
    return http.delete(`/api/user/${id}`)
  },

  /**
   * 批量删除用户
   */
  deleteBatch(ids: number[]): Promise<ApiResponse<void>> {
    return http.delete('/api/user/batch', { params: { ids } })
  },

  /**
   * 根据用户ID查询角色列表
   */
  getRolesByUserId(userId: number): Promise<ApiResponse<Role[]>> {
    return http.get(`/api/user/${userId}/roles`)
  },

  /**
   * 分配用户角色
   */
  assignRoles(userId: number, roleIds: number[]): Promise<ApiResponse<void>> {
    return http.post(`/api/user/${userId}/roles`, roleIds)
  },

  /**
   * 获取用户已分配的角色ID列表
   */
  getUserRoleIds(userId: number): Promise<ApiResponse<number[]>> {
    return http.get(`/api/user/${userId}/role-ids`)
  },

  /**
   * 更新用户密码
   */
  updatePassword(userName: string, password: string): Promise<ApiResponse<void>> {
    return http.put('/api/user/updatePassword', null, { params: { userName, password } })
  },

  /**
   * 重置admin用户密码
   */
  resetAdminPassword(): Promise<ApiResponse<void>> {
    return http.post('/api/user/resetAdminPassword')
  }
}
