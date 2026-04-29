<template>
  <div id="app">
    <el-container style="height: 100vh">
      <el-header class="main-header">
        <div class="header-left">
          <el-icon :size="28" class="logo-icon"><Box /></el-icon>
          <span class="app-title">快递收发管理系统</span>
        </div>
        <el-menu
          class="nav-menu"
          :default-active="activeMenu"
          mode="horizontal"
          background-color="#409EFF"
          text-color="rgba(255, 255, 255, 0.8)"
          active-text-color="#ffffff"
          router
        >
          <el-menu-item index="/dashboard">
            <el-icon><TrendCharts /></el-icon>
            <span>数据看板</span>
          </el-menu-item>
          <el-menu-item index="/list">
            <el-icon><List /></el-icon>
            <span>快递列表</span>
          </el-menu-item>
        </el-menu>
      </el-header>
      <el-main style="background-color: #f5f5f5; padding: 20px">
        <router-view></router-view>
      </el-main>
    </el-container>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import { Box, TrendCharts, List } from '@element-plus/icons-vue'

const route = useRoute()
const activeMenu = computed(() => route.path)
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
</style>