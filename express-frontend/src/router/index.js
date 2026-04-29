import { createRouter, createWebHistory } from 'vue-router'
import ExpressList from '../views/ExpressList.vue'

const routes = [
  {
    path: '/',
    name: 'ExpressList',
    component: ExpressList
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router