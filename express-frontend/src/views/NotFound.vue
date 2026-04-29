<template>
  <div class="not-found">
    <el-card shadow="never" class="error-card">
      <div class="error-content">
        <div class="error-code">404</div>
        <div class="error-message">
          <h2>页面未找到</h2>
          <p>抱歉，您访问的页面不存在或已被移除</p>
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
import { ArrowLeft, HomeFilled } from '@element-plus/icons-vue'

const router = useRouter()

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
.not-found {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100%;
  padding: 40px;
}

.error-card {
  text-align: center;
  padding: 60px 80px;
  max-width: 500px;
}

.error-content {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.error-code {
  font-size: 120px;
  font-weight: bold;
  color: #409EFF;
  line-height: 1;
  text-shadow: 4px 4px 0 rgba(64, 158, 255, 0.2);
}

.error-message {
  margin-top: 20px;
  margin-bottom: 40px;
}

.error-message h2 {
  font-size: 24px;
  color: #303133;
  margin-bottom: 10px;
}

.error-message p {
  font-size: 14px;
  color: #909399;
}

.error-actions {
  display: flex;
  gap: 15px;
}
</style>
