import { ref, computed } from 'vue'
import request from '@/utils/request'

const TOKEN_KEY = 'express_token'
const USER_STORAGE_KEY = 'express_management_user'

const userInfo = ref(null)
const token = ref(null)
const initialized = ref(false)

const mockUsers = [
  {
    username: 'admin',
    password: 'admin123',
    role: 'admin',
    name: '系统管理员',
    token: 'admin_token_001'
  },
  {
    username: 'user',
    password: 'user123',
    role: 'employee',
    name: '普通员工',
    token: 'employee_token_001'
  }
]

export function useUserStore() {
  const isLoggedIn = computed(() => !!token.value && !!userInfo.value)
  
  const username = computed(() => userInfo.value?.username || '')
  
  const role = computed(() => userInfo.value?.role || '')
  
  const name = computed(() => userInfo.value?.name || '')
  
  const isAdmin = computed(() => role.value === 'admin')
  
  const isEmployee = computed(() => role.value === 'employee')
  
  const getToken = () => {
    if (token.value) return token.value
    try {
      return localStorage.getItem(TOKEN_KEY)
    } catch (e) {
      return null
    }
  }
  
  const setToken = (newToken) => {
    token.value = newToken
    try {
      if (newToken) {
        localStorage.setItem(TOKEN_KEY, newToken)
      } else {
        localStorage.removeItem(TOKEN_KEY)
      }
    } catch (e) {
      console.error('存储 Token 失败:', e)
    }
  }
  
  const setUserInfo = (info) => {
    userInfo.value = info
    try {
      if (info) {
        localStorage.setItem(USER_STORAGE_KEY, JSON.stringify(info))
      } else {
        localStorage.removeItem(USER_STORAGE_KEY)
      }
    } catch (e) {
      console.error('存储用户信息失败:', e)
    }
  }
  
  const clearAuth = () => {
    token.value = null
    userInfo.value = null
    try {
      localStorage.removeItem(TOKEN_KEY)
      localStorage.removeItem(USER_STORAGE_KEY)
    } catch (e) {
      console.error('清除认证信息失败:', e)
    }
  }
  
  const initFromStorage = () => {
    try {
      const storedToken = localStorage.getItem(TOKEN_KEY)
      const storedUser = localStorage.getItem(USER_STORAGE_KEY)
      
      if (storedToken) {
        token.value = storedToken
      }
      
      if (storedUser) {
        userInfo.value = JSON.parse(storedUser)
      }
    } catch (e) {
      console.error('从本地存储初始化失败:', e)
      clearAuth()
    }
  }
  
  const validateToken = async () => {
    if (initialized.value) {
      return isLoggedIn.value
    }
    
    initFromStorage()
    
    const currentToken = getToken()
    
    if (!currentToken) {
      initialized.value = true
      return false
    }
    
    try {
      const response = await request({
        url: '/auth/validate',
        method: 'post',
        skipErrorHandler: true
      })
      
      if (response && response.code === 200 && response.data) {
        setUserInfo(response.data)
        initialized.value = true
        return true
      } else {
        clearAuth()
        initialized.value = true
        return false
      }
    } catch (error) {
      console.warn('Token 验证失败:', error)
      clearAuth()
      initialized.value = true
      return false
    }
  }
  
  const login = (username, password) => {
    return new Promise((resolve, reject) => {
      setTimeout(async () => {
        const user = mockUsers.find(
          u => u.username === username && u.password === password
        )
        
        if (user) {
          try {
            const loginResponse = await request({
              url: '/auth/login',
              method: 'post',
              data: {
                username: user.username,
                password: user.password
              },
              skipErrorHandler: true
            })
            
            let userData = {
              username: user.username,
              role: user.role,
              name: user.name
            }
            let newToken = user.token
            
            if (loginResponse && loginResponse.code === 200 && loginResponse.data) {
              const serverData = loginResponse.data
              if (serverData.token) {
                newToken = serverData.token
              }
              if (serverData.userInfo) {
                userData = serverData.userInfo
              }
            }
            
            setToken(newToken)
            setUserInfo(userData)
            initialized.value = true
            
            resolve({
              success: true,
              user: userData
            })
          } catch (error) {
            console.warn('后端登录失败，使用模拟数据:', error)
            const userData = {
              username: user.username,
              role: user.role,
              name: user.name
            }
            setToken(user.token)
            setUserInfo(userData)
            initialized.value = true
            
            resolve({
              success: true,
              user: userData
            })
          }
        } else {
          reject(new Error('用户名或密码错误'))
        }
      }, 300)
    })
  }
  
  const logout = () => {
    clearAuth()
    initialized.value = false
  }
  
  const initUser = initFromStorage
  
  return {
    userInfo,
    token,
    initialized,
    isLoggedIn,
    username,
    role,
    name,
    isAdmin,
    isEmployee,
    getToken,
    setToken,
    setUserInfo,
    clearAuth,
    initUser,
    initFromStorage,
    validateToken,
    login,
    logout
  }
}
