<template>
  <div id="app">
    <router-view v-if="route.path === '/login'" />
    
    <el-container style="height: 100vh" v-else>
      <el-header class="main-header">
        <div class="header-left">
          <el-icon :size="28" class="logo-icon"><Box /></el-icon>
          <span class="app-title">快递收发管理系统</span>
        </div>
        
        <el-menu
          class="nav-menu"
          :default-active="activeMenuKey"
          mode="horizontal"
          background-color="#409EFF"
          text-color="rgba(255, 255, 255, 0.8)"
          active-text-color="#ffffff"
          router
        >
          <el-menu-item
            v-for="menu in filteredMenus"
            :key="menu.path"
            :index="menu.path"
          >
            <el-icon><component :is="menu.icon" /></el-icon>
            <span>{{ menu.title }}</span>
          </el-menu-item>
        </el-menu>
        
        <div class="header-right">
          <el-dropdown @command="handleDropdownCommand">
            <span class="user-info">
              <el-icon><UserFilled /></el-icon>
              <span class="user-name">{{ userStore.name }}</span>
              <el-tag :type="userStore.isAdmin ? 'danger' : 'primary'" size="small" effect="dark" class="role-tag">
                {{ userStore.isAdmin ? '管理员' : '员工' }}
              </el-tag>
              <el-icon class="dropdown-icon"><ArrowDown /></el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="profile" disabled>
                  <el-icon><User /></el-icon>
                  个人信息
                </el-dropdown-item>
                <el-dropdown-item divided command="logout">
                  <el-icon><SwitchButton /></el-icon>
                  退出登录
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>
      
      <el-main style="background-color: #f5f5f5; padding: 0; display: flex; flex-direction: column">
        <div class="breadcrumb-bar" v-if="currentBreadcrumb.length > 0">
          <el-breadcrumb separator="/">
            <el-breadcrumb-item
              v-for="(item, index) in currentBreadcrumb"
              :key="index"
              :to="item.path ? { path: item.path } : undefined"
            >
              <template v-if="item.icon">
                <el-icon><component :is="item.icon" /></el-icon>
              </template>
              {{ item.title }}
            </el-breadcrumb-item>
          </el-breadcrumb>
        </div>
        
        <div class="content-wrapper">
          <Forbidden v-if="isForbidden" />
          <router-view v-else></router-view>
        </div>
      </el-main>
    </el-container>
  </div>
</template>

<script setup>
import { computed, watch, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { ElMessageBox, ElMessage } from 'element-plus'
import Forbidden from '@/views/Forbidden.vue'
import { 
  Box, 
  TrendCharts, 
  List, 
  UserFilled, 
  ArrowDown, 
  User, 
  SwitchButton,
  Setting
} from '@element-plus/icons-vue'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const menuConfig = [
  {
    path: '/dashboard',
    title: '数据看板',
    icon: TrendCharts,
    roles: ['admin', 'employee'],
    menuKey: '/dashboard'
  },
  {
    path: '/list',
    title: '快递列表',
    icon: List,
    roles: ['admin', 'employee'],
    menuKey: '/list'
  },
  {
    path: '/admin',
    title: '系统管理',
    icon: Setting,
    roles: ['admin'],
    menuKey: '/admin'
  }
]

const filteredMenus = computed(() => {
  return menuConfig.filter(menu => {
    if (!menu.roles) return true
    return menu.roles.includes(userStore.role.value)
  })
})

const activeMenuKey = computed(() => {
  const path = route.path
  const queryString = route.fullPath.substring(path.length)
  
  const matchedMenu = filteredMenus.value.find(menu => {
    if (menu.menuKey) {
      return path === menu.menuKey || path.startsWith(menu.menuKey + '/')
    }
    return path === menu.path
  })
  
  return matchedMenu ? matchedMenu.path : path
})

const currentBreadcrumb = computed(() => {
  if (route.meta.breadcrumb) {
    return route.meta.breadcrumb
  }
  
  const defaultBreadcrumb = []
  
  if (route.path !== '/dashboard') {
    defaultBreadcrumb.push({ title: '首页', path: '/dashboard' })
  }
  
  if (route.meta.title) {
    defaultBreadcrumb.push({ title: route.meta.title })
  }
  
  return defaultBreadcrumb
})

const isForbidden = computed(() => {
  return route.meta._forbidden === true
})

const handleDropdownCommand = async (command) => {
  if (command === 'logout') {
    try {
      await ElMessageBox.confirm(
        '确定要退出登录吗？',
        '提示',
        {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }
      )
      userStore.logout()
      ElMessage.success('已退出登录')
      router.push('/login')
    } catch {
    }
  }
}

watch(
  () => route.fullPath,
  () => {
    if (userStore.isLoggedIn.value) {
    }
  }
)

onMounted(() => {
  if (!userStore.isLoggedIn.value && route.path !== '/login' && route.path !== '/404') {
    userStore.initUser()
  }
})
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

html, body {
  height: 100%;
  font-family: 'Helvetica Neue', Helvetica, 'PingFang SC', 'Hiragino Sans GB', 'Microsoft YaHei', Arial, sans-serif;
}

#app {
  height: 100%;
}

.main-header {
  background-color: #409EFF;
  color: white;
  display: flex;
  align-items: center;
  padding: 0 20px;
  height: 60px;
  flex-shrink: 0;
}

.header-left {
  display: flex;
  align-items: center;
  margin-right: 40px;
}

.logo-icon {
  margin-right: 12px;
}

.app-title {
  font-size: 20px;
  font-weight: bold;
  letter-spacing: 1px;
}

.nav-menu {
  border-bottom: none;
  flex: 1;
}

.nav-menu .el-menu-item {
  height: 60px;
  line-height: 60px;
  font-size: 16px;
  border-bottom: none;
}

.nav-menu .el-menu-item:hover,
.nav-menu .el-menu-item.is-active {
  background-color: rgba(255, 255, 255, 0.15);
}

.header-right {
  margin-left: auto;
  display: flex;
  align-items: center;
}

.user-info {
  display: flex;
  align-items: center;
  cursor: pointer;
  padding: 8px 12px;
  border-radius: 4px;
  transition: background-color 0.2s;
}

.user-info:hover {
  background-color: rgba(255, 255, 255, 0.1);
}

.user-name {
  margin: 0 8px;
  font-size: 14px;
}

.role-tag {
  margin-right: 6px;
}

.dropdown-icon {
  font-size: 12px;
}

.breadcrumb-bar {
  background-color: #fff;
  padding: 12px 24px;
  border-bottom: 1px solid #EBEEF5;
  flex-shrink: 0;
}

.breadcrumb-bar :deep(.el-breadcrumb__item:last-child .el-breadcrumb__inner) {
  color: #303133;
  font-weight: 500;
}

.content-wrapper {
  flex: 1;
  padding: 20px;
  overflow-y: auto;
}

.el-breadcrumb__inner {
  display: flex;
  align-items: center;
  gap: 4px;
}
</style>