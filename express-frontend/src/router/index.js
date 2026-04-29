import { createRouter, createWebHistory } from 'vue-router'
import ExpressList from '../views/ExpressList.vue'
import Dashboard from '../views/Dashboard.vue'
import Login from '../views/Login.vue'
import NotFound from '../views/NotFound.vue'
import { useUserStore } from '@/stores/user'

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
    component: {
      template: '<div class="admin-page"><el-card><template #header><span>系统管理</span></template><p style="text-align: center; padding: 60px; color: #909399;">管理员专属页面，普通员工无法访问</p></el-card></div>'
    },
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
  routes
})

router.beforeEach((to, from, next) => {
  const userStore = useUserStore()
  
  if (!userStore.isLoggedIn.value) {
    userStore.initUser()
  }
  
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
      next('/404')
      return
    }
  }
  
  next()
})

export default router