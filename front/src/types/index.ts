/**
 * 全局类型定义
 */

// 用户信息
export interface UserInfo {
  userId: number
  username: string
  realName: string
  deptId?: number
  deptName?: string
  roles: string[]
  permissions: string[]
}

// 登录请求
export interface LoginRequest {
  username: string
  password: string
  captcha?: string
}

// 登录响应
export interface LoginResponse {
  token: string
  userInfo: UserInfo
}

// 菜单
export interface MenuItem {
  id: number
  menuName: string
  parentId: number
  menuType: number
  path?: string
  component?: string
  icon?: string
  sortOrder: number
  permission?: string
  children?: MenuItem[]
}

// 分页请求
export interface PageRequest {
  current: number
  size: number
}

// 分页响应
export interface PageResponse<T> {
  records: T[]
  total: number
  size: number
  current: number
  pages: number
}

// API响应
export interface ApiResponse<T = any> {
  code: number
  msg: string
  data: T
}
