/**
 * 用户状态管理
 */
import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { authApi } from '@/api/auth'
import type { UserInfo, LoginRequest, MenuItem } from '@/types'
import type { UserState } from '@/types/user'

export const useUserStore = defineStore('user', () => {
  // 状态
  const token = ref<string>(localStorage.getItem('token') || '')
  const userInfo = ref<UserInfo | null>(
    localStorage.getItem('userInfo') ? JSON.parse(localStorage.getItem('userInfo')!) : null
  )
  const menuTree = ref<MenuItem[]>([])

  // 计算属性
  const isLoggedIn = computed(() => !!token.value)
  const roles = computed(() => userInfo.value?.roles || [])
  const permissions = computed(() => userInfo.value?.permissions || [])

  /**
   * 用户登录
   */
  async function login(loginData: LoginRequest) {
    const { data } = await authApi.login(loginData)
    token.value = data.token
    userInfo.value = data.userInfo

    localStorage.setItem('token', data.token)
    localStorage.setItem('userInfo', JSON.stringify(data.userInfo))
  }

  /**
   * 用户登出
   */
  async function logout() {
    try {
      await authApi.logout()
    } finally {
      token.value = ''
      userInfo.value = null
      menuTree.value = []

      localStorage.removeItem('token')
      localStorage.removeItem('userInfo')
    }
  }

  /**
   * 获取当前用户信息
   */
  async function getCurrentUser() {
    const { data } = await authApi.getCurrentUser()
    userInfo.value = data.userInfo
    localStorage.setItem('userInfo', JSON.stringify(data.userInfo))
  }

  /**
   * 获取用户菜单树
   */
  async function getMenuTree() {
    const { data } = await authApi.getMenuTree()
    menuTree.value = data
  }

  /**
   * 检查是否有指定权限
   */
  function hasPermission(permission: string): boolean {
    return permissions.value.includes(permission) || permissions.value.includes('*:*:*')
  }

  /**
   * 检查是否有指定角色
   */
  function hasRole(role: string): boolean {
    return roles.value.includes(role) || roles.value.includes('admin')
  }

  return {
    token,
    userInfo,
    menuTree,
    isLoggedIn,
    roles,
    permissions,
    login,
    logout,
    getCurrentUser,
    getMenuTree,
    hasPermission,
    hasRole
  }
})
