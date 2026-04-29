import axios from 'axios'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/stores/user'

const service = axios.create({
  baseURL: '/api',
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json;charset=utf-8'
  }
})

service.interceptors.request.use(
  config => {
    const userStore = useUserStore()
    const token = userStore.getToken()
    
    if (token) {
      config.headers['Authorization'] = `Bearer ${token}`
    }
    
    return config
  },
  error => {
    console.log('请求错误:', error)
    return Promise.reject(error)
  }
)

service.interceptors.response.use(
  response => {
    const res = response.data
    const skipErrorHandler = response.config.skipErrorHandler
    
    if (res.code === 200) {
      return res
    } else {
      if (res.code === 401) {
        const userStore = useUserStore()
        userStore.clearAuth()
        
        if (!skipErrorHandler) {
          ElMessage.error('登录已过期，请重新登录')
          setTimeout(() => {
            window.location.href = '/login'
          }, 1000)
        }
        return Promise.reject(new Error('登录已过期'))
      }
      
      if (res.code === 403) {
        if (!skipErrorHandler) {
          ElMessage.error('无权访问此资源')
        }
        return Promise.reject(new Error('无权访问'))
      }
      
      if (!skipErrorHandler) {
        ElMessage.error(res.message || '请求失败')
      }
      return Promise.reject(new Error(res.message || '请求失败'))
    }
  },
  error => {
    const skipErrorHandler = error.config?.skipErrorHandler
    
    console.log('响应错误:', error)
    
    if (error.response) {
      const { status } = error.response
      
      if (status === 401) {
        const userStore = useUserStore()
        userStore.clearAuth()
        
        if (!skipErrorHandler) {
          ElMessage.error('登录已过期，请重新登录')
          setTimeout(() => {
            window.location.href = '/login'
          }, 1000)
        }
        return Promise.reject(new Error('登录已过期'))
      }
      
      if (status === 403) {
        if (!skipErrorHandler) {
          ElMessage.error('无权访问此资源')
        }
        return Promise.reject(new Error('无权访问'))
      }
      
      if (status === 404) {
        if (!skipErrorHandler) {
          ElMessage.error('请求的资源不存在')
        }
        return Promise.reject(new Error('资源不存在'))
      }
      
      if (status >= 500) {
        if (!skipErrorHandler) {
          ElMessage.error('服务器错误，请稍后重试')
        }
        return Promise.reject(new Error('服务器错误'))
      }
    }
    
    if (!skipErrorHandler) {
      ElMessage.error(error.message || '网络错误')
    }
    return Promise.reject(error)
  }
)

export default service
