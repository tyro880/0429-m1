<template>
  <div class="admin-page">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>系统管理</span>
          <el-tag type="danger" effect="dark">仅管理员可见</el-tag>
        </div>
      </template>
      
      <el-row :gutter="20">
        <el-col :span="8">
          <el-card shadow="hover" class="menu-card">
            <div class="menu-icon" style="background: linear-gradient(135deg, #667eea, #764ba2)">
              <el-icon :size="36"><UserFilled /></el-icon>
            </div>
            <div class="menu-info">
              <h3>用户管理</h3>
              <p>管理系统用户账号和权限</p>
            </div>
          </el-card>
        </el-col>
        
        <el-col :span="8">
          <el-card shadow="hover" class="menu-card">
            <div class="menu-icon" style="background: linear-gradient(135deg, #11998e, #38ef7d)">
              <el-icon :size="36"><Setting /></el-icon>
            </div>
            <div class="menu-info">
              <h3>系统设置</h3>
              <p>配置系统参数和规则</p>
            </div>
          </el-card>
        </el-col>
        
        <el-col :span="8">
          <el-card shadow="hover" class="menu-card">
            <div class="menu-icon" style="background: linear-gradient(135deg, #f093fb, #f5576c)">
              <el-icon :size="36"><Document /></el-icon>
            </div>
            <div class="menu-info">
              <h3>日志管理</h3>
              <p>查看系统操作日志</p>
            </div>
          </el-card>
        </el-col>
      </el-row>
      
      <div class="notice-box" style="margin-top: 30px">
        <el-alert
          title="权限说明"
          type="info"
          :closable="false"
          show-icon
        >
          <template #default>
            <p>此页面仅供管理员访问，普通员工用户无法访问。</p>
            <p>系统通过 Token 验证权限，即使本地数据被篡改，后端也会进行二次校验。</p>
          </template>
        </el-alert>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { UserFilled, Setting, Document } from '@element-plus/icons-vue'
</script>

<style scoped>
.admin-page {
  width: 100%;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 18px;
  font-weight: bold;
}

.menu-card {
  text-align: center;
  cursor: pointer;
  transition: all 0.3s ease;
}

.menu-card:hover {
  transform: translateY(-5px);
}

.menu-icon {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  margin: 0 auto 15px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
}

.menu-info h3 {
  font-size: 16px;
  color: #303133;
  margin-bottom: 5px;
}

.menu-info p {
  font-size: 12px;
  color: #909399;
}
</style>
