/**
 * 认证相关API
 */
import { http } from '@/utils/request'
import type { LoginRequest, LoginResponse, MenuItem, ApiResponse } from '@/types'

export const authApi = {
  /**
   * 用户登录
   */
  login(data: LoginRequest): Promise<ApiResponse<LoginResponse>> {
    return http.post('/api/auth/login', data)
  },

  /**
   * 用户登出
   */
  logout(): Promise<ApiResponse<void>> {
    return http.post('/api/auth/logout')
  },

  /**
   * 获取当前用户信息
   */
  getCurrentUser(): Promise<ApiResponse<LoginResponse>> {
    return http.get('/api/auth/currentUser')
  },

  /**
   * 获取用户菜单树
   */
  getMenuTree(): Promise<ApiResponse<MenuItem[]>> {
    return http.get('/api/auth/menu')
  }
}
