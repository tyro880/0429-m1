<template>
  <div class="express-list">
    <el-card class="box-card">
      <template #header>
        <div class="card-header">
          <span>快递列表</span>
          <div class="header-right">
            <el-input
              v-model="searchKeyword"
              placeholder="请输入快递单号或收件人搜索"
              style="width: 280px; margin-right: 10px"
              clearable
              @clear="handleSearch"
              @keyup.enter="handleSearch"
            >
              <template #append>
                <el-button icon="Search" @click="handleSearch" />
              </template>
            </el-input>
            <el-button type="success" @click="openAddDialog">
              <el-icon><Plus /></el-icon>
              入库登记
            </el-button>
            <el-button type="primary" @click="refreshData">
              <el-icon><Refresh /></el-icon>
              刷新
            </el-button>
          </div>
        </div>
      </template>
      
      <el-table :data="expressList" style="width: 100%" v-loading="loading" stripe>
        <el-table-column prop="id" label="ID" width="80" align="center" />
        <el-table-column prop="expressNo" label="快递单号" min-width="200" align="center" />
        <el-table-column prop="receiver" label="收件人" width="120" align="center" />
        <el-table-column prop="status" label="状态" width="100" align="center">
          <template #default="scope">
            <el-tag :type="scope.row.status === '待取' ? 'danger' : 'success'" effect="dark">
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="入库时间" min-width="180" align="center">
          <template #default="scope">
            {{ formatTime(scope.row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120" align="center" fixed="right">
          <template #default="scope">
            <el-button
              type="primary"
              size="small"
              :disabled="scope.row.status === '已取'"
              @click="handlePickup(scope.row)"
            >
              取件
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      
      <el-empty v-if="expressList.length === 0 && !loading" description="暂无快递数据" />
    </el-card>

    <el-dialog
      v-model="addDialogVisible"
      title="快递入库登记"
      width="500px"
      :close-on-click-modal="false"
    >
      <el-form :model="addForm" :rules="addRules" ref="addFormRef" label-width="100px">
        <el-form-item label="快递单号" prop="expressNo">
          <el-input v-model="addForm.expressNo" placeholder="请输入快递单号" />
        </el-form-item>
        <el-form-item label="收件人" prop="receiver">
          <el-input v-model="addForm.receiver" placeholder="请输入收件人姓名" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="addDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleAdd" :loading="addLoading">确认入库</el-button>
      </template>
    </el-dialog>

    <el-dialog
      v-model="pickupDialogVisible"
      title="确认取件"
      width="400px"
    >
      <div style="text-align: center; padding: 20px 0">
        <el-icon :size="60" color="#E6A23C"><Warning /></el-icon>
        <p style="margin-top: 20px; font-size: 16px">
          确认以下快递已被取件？
        </p>
        <p style="margin-top: 10px; color: #666">
          快递单号：<span style="font-weight: bold">{{ currentExpress?.expressNo }}</span>
        </p>
        <p style="margin-top: 5px; color: #666">
          收件人：<span style="font-weight: bold">{{ currentExpress?.receiver }}</span>
        </p>
      </div>
      <template #footer>
        <el-button @click="pickupDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmPickup" :loading="pickupLoading">确认取件</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { getAllExpress, searchExpress, addExpress, pickupExpress } from '@/api/express'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'

const expressList = ref([])
const loading = ref(false)
const searchKeyword = ref('')

const addDialogVisible = ref(false)
const addLoading = ref(false)
const addFormRef = ref<FormInstance>()
const addForm = reactive({
  expressNo: '',
  receiver: ''
})
const addRules: FormRules = {
  expressNo: [{ required: true, message: '请输入快递单号', trigger: 'blur' }],
  receiver: [{ required: true, message: '请输入收件人', trigger: 'blur' }]
}

const pickupDialogVisible = ref(false)
const pickupLoading = ref(false)
const currentExpress = ref(null)

const formatTime = (time) => {
  if (!time) return '-'
  const date = new Date(time)
  const year = date.getFullYear()
  const month = String(date.getMonth() + 1).padStart(2, '0')
  const day = String(date.getDate()).padStart(2, '0')
  const hours = String(date.getHours()).padStart(2, '0')
  const minutes = String(date.getMinutes()).padStart(2, '0')
  const seconds = String(date.getSeconds()).padStart(2, '0')
  return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`
}

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getAllExpress()
    expressList.value = res.data || []
  } catch (error) {
    console.error('获取数据失败:', error)
    ElMessage.error('获取数据失败')
  } finally {
    loading.value = false
  }
}

const refreshData = () => {
  searchKeyword.value = ''
  fetchData()
}

const handleSearch = async () => {
  loading.value = true
  try {
    const res = await searchExpress(searchKeyword.value)
    expressList.value = res.data || []
    if (searchKeyword.value) {
      ElMessage.info(`搜索完成，共找到 ${expressList.value.length} 条记录`)
    }
  } catch (error) {
    console.error('搜索失败:', error)
    ElMessage.error('搜索失败')
  } finally {
    loading.value = false
  }
}

const openAddDialog = () => {
  addForm.expressNo = ''
  addForm.receiver = ''
  addFormRef.value?.resetFields()
  addDialogVisible.value = true
}

const handleAdd = async () => {
  if (!addFormRef.value) return
  await addFormRef.value.validate(async (valid) => {
    if (valid) {
      addLoading.value = true
      try {
        await addExpress({
          expressNo: addForm.expressNo,
          receiver: addForm.receiver
        })
        ElMessage.success('入库成功')
        addDialogVisible.value = false
        fetchData()
      } catch (error) {
        console.error('入库失败:', error)
      } finally {
        addLoading.value = false
      }
    }
  })
}

const handlePickup = (row) => {
  currentExpress.value = row
  pickupDialogVisible.value = true
}

const confirmPickup = async () => {
  if (!currentExpress.value) return
  pickupLoading.value = true
  try {
    await pickupExpress(currentExpress.value.id)
    ElMessage.success('取件成功')
    pickupDialogVisible.value = false
    fetchData()
  } catch (error) {
    console.error('取件失败:', error)
  } finally {
    pickupLoading.value = false
  }
}

onMounted(() => {
  fetchData()
})
</script>

<style scoped>
.express-list {
  width: 100%;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 18px;
  font-weight: bold;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 10px;
}
</style>
