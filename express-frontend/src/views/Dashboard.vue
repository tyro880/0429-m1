<template>
  <div class="dashboard">
    <div class="stats-cards">
      <el-card shadow="hover" class="stat-card inbound-card">
        <div class="card-icon">
          <el-icon :size="32"><Inbox /></el-icon>
        </div>
        <div class="card-content">
          <div class="card-value">{{ stats.todayInbound }}</div>
          <div class="card-label">今日入库数</div>
        </div>
      </el-card>
      
      <el-card shadow="hover" class="stat-card pickup-card">
        <div class="card-icon">
          <el-icon :size="32"><Box /></el-icon>
        </div>
        <div class="card-content">
          <div class="card-value">{{ stats.todayPickup }}</div>
          <div class="card-label">今日取件数</div>
        </div>
      </el-card>
      
      <el-card shadow="hover" class="stat-card overdue-card">
        <div class="card-icon">
          <el-icon :size="32"><Warning /></el-icon>
        </div>
        <div class="card-content">
          <div class="card-value">{{ stats.overdueCount }}</div>
          <div class="card-label">滞留件数(超3天)</div>
        </div>
      </el-card>
      
      <el-card shadow="hover" class="stat-card trend-card">
        <div class="card-icon">
          <el-icon :size="32"><TrendCharts /></el-icon>
        </div>
        <div class="card-content">
          <div class="card-value">{{ weekInboundTotal }}</div>
          <div class="card-label">近7天入库总量</div>
        </div>
      </el-card>
    </div>
    
    <el-card shadow="never" class="chart-card">
      <template #header>
        <div class="chart-header">
          <span>近7天入库/取件趋势</span>
          <el-button type="primary" link @click="refreshData">
            <el-icon><Refresh /></el-icon>
            刷新
          </el-button>
        </div>
      </template>
      <div ref="chartRef" class="chart-container"></div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, onUnmounted, computed, watch } from 'vue'
import { Inbox, Box, Warning, TrendCharts, Refresh } from '@element-plus/icons-vue'
import * as echarts from 'echarts'
import { getTodayInboundCount, getTodayPickupCount, getOverdueCount, getLast7DaysTrend } from '@/api/express'
import { ElMessage } from 'element-plus'

const chartRef = ref(null)
let chartInstance = null

const stats = reactive({
  todayInbound: 0,
  todayPickup: 0,
  overdueCount: 0
})

const trendData = ref([])

const weekInboundTotal = computed(() => {
  return trendData.value.reduce((sum, item) => sum + (item.inboundCount || 0), 0)
})

const initChart = () => {
  if (!chartRef.value) return
  
  chartInstance = echarts.init(chartRef.value)
  
  const dates = trendData.value.map(item => {
    const dateStr = item.date
    const month = dateStr.substring(5, 7)
    const day = dateStr.substring(8, 10)
    return `${month}-${day}`
  })
  
  const inboundCounts = trendData.value.map(item => item.inboundCount || 0)
  const pickupCounts = trendData.value.map(item => item.pickupCount || 0)
  
  const option = {
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'cross'
      }
    },
    legend: {
      data: ['入库量', '取件量'],
      top: 10
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      top: '15%',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      boundaryGap: false,
      data: dates,
      axisLabel: {
        color: '#606266'
      }
    },
    yAxis: {
      type: 'value',
      axisLabel: {
        color: '#606266'
      }
    },
    series: [
      {
        name: '入库量',
        type: 'line',
        smooth: true,
        symbol: 'circle',
        symbolSize: 8,
        lineStyle: {
          color: '#409EFF',
          width: 3
        },
        itemStyle: {
          color: '#409EFF'
        },
        areaStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: 'rgba(64, 158, 255, 0.3)' },
            { offset: 1, color: 'rgba(64, 158, 255, 0.05)' }
          ])
        },
        data: inboundCounts
      },
      {
        name: '取件量',
        type: 'line',
        smooth: true,
        symbol: 'circle',
        symbolSize: 8,
        lineStyle: {
          color: '#67C23A',
          width: 3
        },
        itemStyle: {
          color: '#67C23A'
        },
        areaStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: 'rgba(103, 194, 58, 0.3)' },
            { offset: 1, color: 'rgba(103, 194, 58, 0.05)' }
          ])
        },
        data: pickupCounts
      }
    ]
  }
  
  chartInstance.setOption(option)
}

const fetchStats = async () => {
  try {
    const [inboundRes, pickupRes, overdueRes, trendRes] = await Promise.all([
      getTodayInboundCount(),
      getTodayPickupCount(),
      getOverdueCount(),
      getLast7DaysTrend()
    ])
    
    stats.todayInbound = inboundRes.data ?? 0
    stats.todayPickup = pickupRes.data ?? 0
    stats.overdueCount = overdueRes.data ?? 0
    trendData.value = trendRes.data ?? []
    
    if (chartInstance) {
      initChart()
    }
  } catch (error) {
    console.error('获取统计数据失败:', error)
    ElMessage.error('获取统计数据失败')
  }
}

const refreshData = () => {
  fetchStats()
}

const handleResize = () => {
  if (chartInstance) {
    chartInstance.resize()
  }
}

watch(trendData, () => {
  if (chartInstance) {
    initChart()
  }
}, { deep: true })

onMounted(() => {
  fetchStats()
  window.addEventListener('resize', handleResize)
})

onUnmounted(() => {
  if (chartInstance) {
    chartInstance.dispose()
    chartInstance = null
  }
  window.removeEventListener('resize', handleResize)
})
</script>

<style scoped>
.dashboard {
  width: 100%;
}

.stats-cards {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  margin-bottom: 20px;
}

.stat-card {
  display: flex;
  align-items: center;
  cursor: pointer;
  transition: all 0.3s ease;
}

.stat-card:hover {
  transform: translateY(-5px);
}

.card-icon {
  width: 70px;
  height: 70px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 20px;
}

.inbound-card .card-icon {
  background: linear-gradient(135deg, #409EFF, #66B1FF);
  color: white;
}

.pickup-card .card-icon {
  background: linear-gradient(135deg, #67C23A, #85CE61);
  color: white;
}

.overdue-card .card-icon {
  background: linear-gradient(135deg, #E6A23C, #EBB563);
  color: white;
}

.trend-card .card-icon {
  background: linear-gradient(135deg, #909399, #B4B4B4);
  color: white;
}

.card-content {
  flex: 1;
}

.card-value {
  font-size: 32px;
  font-weight: bold;
  color: #303133;
  line-height: 1;
}

.card-label {
  font-size: 14px;
  color: #909399;
  margin-top: 8px;
}

.chart-card {
  width: 100%;
}

.chart-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 18px;
  font-weight: bold;
}

.chart-container {
  width: 100%;
  height: 400px;
}

@media (max-width: 1200px) {
  .stats-cards {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .stats-cards {
    grid-template-columns: 1fr;
  }
}
</style>
