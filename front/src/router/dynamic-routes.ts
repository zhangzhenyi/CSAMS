/**
 * 动态路由生成
 */
import type { RouteRecordRaw } from 'vue-router'
import type { MenuItem } from '@/types'

/**
 * 将菜单转换为路由
 */
export function menuToRoute(menu: MenuItem): RouteRecordRaw {
  const route: RouteRecordRaw = {
    path: menu.path || '/',
    name: menu.menuName,
    component: menu.component ? () => import(/* @vite-ignore */ `@/views${menu.component}.vue`) : undefined,
    meta: {
      title: menu.menuName,
      icon: menu.icon,
      permission: menu.permission
    }
  }

  // 处理子菜单
  if (menu.children && menu.children.length > 0) {
    route.children = menu.children.map(child => menuToRoute(child))
  }

  return route
}

/**
 * 批量将菜单转换为路由
 */
export function menusToRoutes(menus: MenuItem[]): RouteRecordRaw[] {
  return menus
    .filter(menu => menu.menuType !== 2) // 排除按钮类型
    .map(menu => menuToRoute(menu))
}
