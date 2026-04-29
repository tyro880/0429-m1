<template>
  <div class="forbidden-page">
    <el-card shadow="never" class="error-card">
      <div class="error-content">
        <div class="error-icon">
          <el-icon :size="80" color="#E6A23C"><Lock /></el-icon>
        </div>
        <div class="error-message">
          <h2>无权访问</h2>
          <p class="error-desc">抱歉，您没有权限访问此页面</p>
          <p class="error-detail">
            当前身份：<el-tag :type="userStore.isAdmin ? 'danger' : 'primary'" size="small" effect="dark">
              {{ userStore.isAdmin ? '管理员' : '普通员工' }}
            </el-tag>
          </p>
          <p class="error-help">如需访问此页面，请联系系统管理员分配权限</p>
        </div>
        <div class="error-actions">
          <el-button type="primary" @click="goBack">
            <el-icon><ArrowLeft /></el-icon>
            返回上一页
          </el-button>
          <el-button type="primary" plain @click="goHome">
            <el-icon><HomeFilled /></el-icon>
            回到首页
          </el-button>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { Lock, ArrowLeft, HomeFilled } from '@element-plus/icons-vue'

const router = useRouter()
const userStore = useUserStore()

const goBack = () => {
  if (window.history.length > 1) {
    router.go(-1)
  } else {
    router.push('/dashboard')
  }
}

const goHome = () => {
  router.push('/dashboard')
}
</script>

<style scoped>
.forbidden-page {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100%;
  padding: 40px;
}

.error-card {
  text-align: center;
  padding: 50px 60px;
  max-width: 500px;
}

.error-content {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.error-icon {
  margin-bottom: 20px;
}

.error-message h2 {
  font-size: 24px;
  color: #303133;
  margin-bottom: 10px;
}

.error-desc {
  font-size: 14px;
  color: #909399;
  margin-bottom: 15px;
}

.error-detail {
  font-size: 14px;
  color: #606266;
  margin-bottom: 8px;
}

.error-help {
  font-size: 12px;
  color: #C0C4CC;
  margin-bottom: 30px;
}

.error-actions {
  display: flex;
  gap: 15px;
}
</style>
