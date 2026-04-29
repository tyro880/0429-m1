import { ref, computed } from 'vue'

const USER_STORAGE_KEY = 'express_management_user'

const userInfo = ref(null)

const mockUsers = [
  {
    username: 'admin',
    password: 'admin123',
    role: 'admin',
    name: '系统管理员'
  },
  {
    username: 'user',
    password: 'user123',
    role: 'employee',
    name: '普通员工'
  }
]

export function useUserStore() {
  const isLoggedIn = computed(() => !!userInfo.value)
  
  const username = computed(() => userInfo.value?.username || '')
  
  const role = computed(() => userInfo.value?.role || '')
  
  const name = computed(() => userInfo.value?.name || '')
  
  const isAdmin = computed(() => role.value === 'admin')
  
  const isEmployee = computed(() => role.value === 'employee')
  
  const initUser = () => {
    try {
      const stored = localStorage.getItem(USER_STORAGE_KEY)
      if (stored) {
        userInfo.value = JSON.parse(stored)
      }
    } catch (e) {
      console.error('读取用户信息失败:', e)
    }
  }
  
  const login = (username, password) => {
    return new Promise((resolve, reject) => {
      const user = mockUsers.find(
        u => u.username === username && u.password === password
      )
      
      setTimeout(() => {
        if (user) {
          const userData = {
            username: user.username,
            role: user.role,
            name: user.name
          }
          userInfo.value = userData
          localStorage.setItem(USER_STORAGE_KEY, JSON.stringify(userData))
          resolve({
            success: true,
            user: userData
          })
        } else {
          reject(new Error('用户名或密码错误'))
        }
      }, 300)
    })
  }
  
  const logout = () => {
    userInfo.value = null
    localStorage.removeItem(USER_STORAGE_KEY)
  }
  
  return {
    userInfo,
    isLoggedIn,
    username,
    role,
    name,
    isAdmin,
    isEmployee,
    initUser,
    login,
    logout
  }
}
