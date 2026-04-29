import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'

const Login = () => import('@/views/Login.vue')
const Dashboard = () => import('@/views/Dashboard.vue')
const ExpressList = () => import('@/views/ExpressList.vue')
const NotFound = () => import('@/views/NotFound.vue')

const routes = [
  {
    path: '/',
    redirect: '/dashboard'
  },
  {
    path: '/login',
    name: 'Login',
    component: Login,
    meta: {
      title: '登录',
      isPublic: true,
      breadcrumb: [{ title: '登录' }]
    }
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: Dashboard,
    meta: {
      title: '数据看板',
      isMenu: true,
      menuKey: '/dashboard',
      roles: ['admin', 'employee'],
      breadcrumb: [
        { title: '首页', path: '/dashboard' },
        { title: '数据看板' }
      ]
    }
  },
  {
    path: '/list',
    name: 'ExpressList',
    component: ExpressList,
    meta: {
      title: '快递列表',
      isMenu: true,
      menuKey: '/list',
      roles: ['admin', 'employee'],
      breadcrumb: [
        { title: '首页', path: '/dashboard' },
        { title: '快递列表' }
      ]
    }
  },
  {
    path: '/admin',
    name: 'Admin',
    component: () => import('@/views/Admin.vue'),
    meta: {
      title: '系统管理',
      isMenu: true,
      menuKey: '/admin',
      roles: ['admin'],
      breadcrumb: [
        { title: '首页', path: '/dashboard' },
        { title: '系统管理' }
      ]
    }
  },
  {
    path: '/404',
    name: 'NotFound',
    component: NotFound,
    meta: {
      title: '页面不存在',
      isPublic: true,
      breadcrumb: [
        { title: '首页', path: '/dashboard' },
        { title: '页面不存在' }
      ]
    }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/404'
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior(to, from, savedPosition) {
    if (savedPosition) {
      return savedPosition
    } else {
      return { top: 0, left: 0 }
    }
  }
})

let initializingPromise = null

async function ensureAuthInitialized() {
  const userStore = useUserStore()
  
  if (!userStore.initialized.value) {
    if (!initializingPromise) {
      initializingPromise = userStore.validateToken()
        .finally(() => {
        initializingPromise = null
      })
    }
    await initializingPromise
  }
  return userStore
}

router.beforeEach(async (to, from, next) => {
  const userStore = await ensureAuthInitialized()
  
  document.title = to.meta.title ? `${to.meta.title} - 快递收发管理系统` : '快递收发管理系统'
  
  if (to.meta.isPublic) {
    if (to.path === '/login' && userStore.isLoggedIn.value) {
      next('/dashboard')
      return
    }
    next()
    return
  }
  
  if (!userStore.isLoggedIn.value) {
    next({
      path: '/login',
      query: { redirect: to.fullPath }
    })
    return
  }
  
  if (to.meta.roles) {
    const hasPermission = to.meta.roles.includes(userStore.role.value)
    if (!hasPermission) {
      to.meta._forbidden = true
    }
  }
  
  next()
})

export default router
