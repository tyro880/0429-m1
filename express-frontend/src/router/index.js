import { createRouter, createWebHistory } from 'vue-router'
import ExpressList from '../views/ExpressList.vue'
import Dashboard from '../views/Dashboard.vue'

const routes = [
  {
    path: '/',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: Dashboard,
    meta: { title: '数据看板' }
  },
  {
    path: '/list',
    name: 'ExpressList',
    component: ExpressList,
    meta: { title: '快递列表' }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router