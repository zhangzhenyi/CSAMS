/**
 * 路由配置
 */
import { createRouter, createWebHistory, type RouteRecordRaw } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'

// 静态路由
const routes: RouteRecordRaw[] = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/login/index.vue'),
    meta: {
      title: '登录',
      requiresAuth: false
    }
  },
  {
    path: '/',
    name: 'Layout',
    component: () => import('@/layouts/default/index.vue'),
    redirect: '/dashboard',
    meta: {
      title: '首页',
      requiresAuth: true
    },
      children: [
      {
        path: '/dashboard',
        name: 'Dashboard',
        component: () => import('@/views/dashboard/index.vue'),
        meta: {
          title: '控制台',
          icon: 'Dashboard',
          requiresAuth: true
        }
      },
      {
        path: '/archive/collection',
        name: 'ArchiveCollection',
        component: () => import('@/views/archive/collection.vue'),
        meta: {
          title: '档案收集',
          icon: 'Document',
          requiresAuth: true
        }
      },
      {
        path: '/archive/organization',
        name: 'ArchiveOrganization',
        component: () => import('@/views/archive/organization.vue'),
        meta: {
          title: '档案整理',
          icon: 'DocumentChecked',
          requiresAuth: true
        }
      },
      {
        path: '/test/execute',
        name: 'TestExecute',
        component: () => import('@/views/test/execute.vue'),
        meta: {
          title: '执行检测',
          icon: 'DocumentChecked',
          requiresAuth: true
        }
      },
      {
        path: '/traceability/parts',
        name: 'TraceabilityParts',
        component: () => import('@/views/traceability/parts.vue'),
        meta: {
          title: '工程部位',
          icon: 'Location',
          requiresAuth: true
        }
      },
      {
        path: '/traceability/timeline',
        name: 'TraceabilityTimeline',
        component: () => import('@/views/traceability/timeline.vue'),
        meta: {
          title: '时间轴',
          icon: 'Clock',
          requiresAuth: true
        }
      },
      {
        path: '/system/archive-type',
        name: 'ArchiveType',
        component: () => import('@/views/system/archive-type.vue'),
        meta: {
          title: '档案类型管理',
          icon: 'Document',
          requiresAuth: true
        }
      },
      {
        path: '/system/user',
        name: 'SystemUser',
        component: () => import('@/views/system/user.vue'),
        meta: {
          title: '用户管理',
          icon: 'User',
          requiresAuth: true
        }
      },
      {
        path: '/system/role',
        name: 'SystemRole',
        component: () => import('@/views/system/role.vue'),
        meta: {
          title: '角色管理',
          icon: 'UserFilled',
          requiresAuth: true
        }
      },
      {
        path: '/system/menu',
        name: 'SystemMenu',
        component: () => import('@/views/system/menu.vue'),
        meta: {
          title: '菜单管理',
          icon: 'Menu',
          requiresAuth: true
        }
      },
      {
        path: '/system/dept',
        name: 'SystemDept',
        component: () => import('@/views/system/dept.vue'),
        meta: {
          title: '部门管理',
          icon: 'OfficeBuilding',
          requiresAuth: true
        }
      }
      ]
  },
  {
    path: '/404',
    name: 'NotFound',
    component: () => import('@/views/error/404.vue'),
    meta: {
      title: '404',
      requiresAuth: false
    }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/404'
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
  const userStore = useUserStore()

  // 设置页面标题
  document.title = to.meta.title ? `${to.meta.title} - 工地电子档案管理系统` : '工地电子档案管理系统'

  // 不需要认证的页面
  if (!to.meta.requiresAuth) {
    next()
    return
  }

  // 未登录跳转到登录页
  if (!userStore.isLoggedIn) {
    ElMessage.warning('请先登录')
    next('/login')
    return
  }

  // 已登录
  next()
})

export default router
