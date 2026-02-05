<template>
  <div class="quality-check-container">
    <el-card>
      <el-row :gutter="20">
        <el-col :span="8">
          <el-card class="check-item" :class="{ passed: checks.authenticity, failed: checks.authenticity === false }">
            <div class="check-header">
              <el-icon :size="40" :color="checks.authenticity === null ? '#909399' : checks.authenticity ? '#67c23a' : '#f56c6c'">
                <DocumentChecked />
              </el-icon>
              <h3>真实性检测</h3>
            </div>
            <div class="check-body">
              <p>验证电子签名和文件哈希值</p>
              <div v-if="checks.authenticity !== null" class="check-result">
                {{ checks.authenticity ? '✓ 检测通过' : '✗ 检测未通过' }}
              </div>
            </div>
            <el-button 
              type="primary" 
              :loading="loading.authenticity"
              @click="executeCheck('authenticity')"
            >
              执行检测
            </el-button>
          </el-card>
        </el-col>

        <el-col :span="8">
          <el-card class="check-item" :class="{ passed: checks.integrity, failed: checks.integrity === false }">
            <div class="check-header">
              <el-icon :size="40" :color="checks.integrity === null ? '#909399' : checks.integrity ? '#67c23a' : '#f56c6c'">
                <Files />
              </el-icon>
              <h3>完整性检测</h3>
            </div>
            <div class="check-body">
              <p>验证文件是否完整无损</p>
              <div v-if="checks.integrity !== null" class="check-result">
                {{ checks.integrity ? '✓ 检测通过' : '✗ 检测未通过' }}
              </div>
            </div>
            <el-button 
              type="primary" 
              :loading="loading.integrity"
              @click="executeCheck('integrity')"
            >
              执行检测
            </el-button>
          </el-card>
        </el-col>

        <el-col :span="8">
          <el-card class="check-item" :class="{ passed: checks.usability, failed: checks.usability === false }">
            <div class="check-header">
              <el-icon :size="40" :color="checks.usability === null ? '#909399' : checks.usability ? '#67c23a' : '#f56c6c'">
                <Reading />
              </el-icon>
              <h3>可用性检测</h3>
            </div>
            <div class="check-body">
              <p>检测文件格式是否可用</p>
              <div v-if="checks.usability !== null" class="check-result">
                {{ checks.usability ? '✓ 检测通过' : '✗ 检测未通过' }}
              </div>
            </div>
            <el-button 
              type="primary" 
              :loading="loading.usability"
              @click="executeCheck('usability')"
            >
              执行检测
            </el-button>
          </el-card>
        </el-col>

        <el-col :span="8">
          <el-card class="check-item" :class="{ passed: checks.security, failed: checks.security === false }">
            <div class="check-header">
              <el-icon :size="40" :color="checks.security === null ? '#909399' : checks.security ? '#67c23a' : '#f56c6c'">
                <Lock />
              </el-icon>
              <h3>安全性检测</h3>
            </div>
            <div class="check-body">
              <p>检测文件是否包含病毒</p>
              <div v-if="checks.security !== null" class="check-result">
                {{ checks.security ? '✓ 检测通过' : '✗ 检测未通过' }}
              </div>
            </div>
            <el-button 
              type="primary" 
              :loading="loading.security"
              @click="executeCheck('security')"
            >
              执行检测
            </el-button>
          </el-card>
        </el-col>

        <el-col :span="24" style="margin-top: 20px;">
          <el-card>
            <div class="all-check">
              <h3>执行全部检测</h3>
              <p>一次性执行真实性、完整性、可用性、安全性四项检测</p>
              <el-button type="primary" size="large" :loading="loading.all" @click="executeAllChecks">
                开始检测
              </el-button>
            </div>
          </el-card>
        </el-col>
      </el-row>

      <!-- 检测历史 -->
      <el-divider />
      <h3>检测历史</h3>
      <el-table :data="checkHistory" border stripe>
        <el-table-column prop="id" label="检测ID" width="100" />
        <el-table-column prop="checkType" label="检测类型" width="120">
          <template #default="{ row }">
            {{ getCheckTypeName(row.checkType) }}
          </template>
        </el-table-column>
        <el-table-column prop="checkStatus" label="检测状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.checkStatus === 2 ? 'success' : row.checkStatus === 3 ? 'danger' : 'info'">
              {{ getCheckStatusName(row.checkStatus) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="checkResult" label="检测结果" show-overflow-tooltip />
        <el-table-column prop="checkTime" label="检测时间" width="180" />
        <el-table-column label="操作" width="120">
          <template #default="{ row }">
            <el-button type="primary" link @click="viewReport(row)">
              查看报告
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 检测报告 -->
      <el-dialog v-model="reportDialogVisible" title="检测报告" width="800px">
        <div v-if="currentReport" class="report-content">
          <el-descriptions :column="2" border>
            <el-descriptions-item label="检测ID">{{ currentReport.id }}</el-descriptions-item>
            <el-descriptions-item label="检测类型">
              {{ getCheckTypeName(currentReport.checkType) }}
            </el-descriptions-item>
            <el-descriptions-item label="检测状态">
              <el-tag :type="currentReport.checkStatus === 2 ? 'success' : 'danger'">
                {{ getCheckStatusName(currentReport.checkStatus) }}
              </el-tag>
            </el-descriptions-item>
            <el-descriptions-item label="检测时间">
              {{ currentReport.checkTime }}
            </el-descriptions-item>
            <el-descriptions-item label="检测结果" :span="2">
              {{ currentReport.checkResult }}
            </el-descriptions-item>
            <el-descriptions-item v-if="currentReport.failReason" label="失败原因" :span="2">
              {{ currentReport.failReason }}
            </el-descriptions-item>
          </el-descriptions>
        </div>
      </el-dialog>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { DocumentChecked, Files, Reading, Lock } from '@element-plus/icons-vue'
import { useRoute } from 'vue-router'
import { qualityCheckApi } from '@/api/qualityCheck'

const route = useRoute()
const fileId = ref(route.params.fileId as string || 1) // 从路由参数获取文件ID
const reportDialogVisible = ref(false)
const currentReport = ref<any>(null)

const checks = reactive({
  authenticity: null as boolean | null,
  integrity: null as boolean | null,
  usability: null as boolean | null,
  security: null as boolean | null
})

const loading = reactive({
  authenticity: false,
  integrity: false,
  usability: false,
  security: false,
  all: false
})

const checkHistory = ref<any[]>([])

const getCheckTypeName = (type: number) => {
  const names = { 1: '真实性', 2: '完整性', 3: '可用性', 4: '安全性' }
  return names[type] || '未知'
}

const getCheckStatusName = (status: number) => {
  const names = { 0: '待检测', 1: '检测中', 2: '检测通过', 3: '检测未通过' }
  return names[status] || '未知'
}

const executeCheck = async (type: string) => {
  loading[type] = true
  try {
    const { data } = await qualityCheckApi[type as keyof typeof qualityCheckApi](Number(fileId.value))
    checks[type as keyof typeof checks] = data.checkStatus === 2
    ElMessage.success('检测完成')
    loadHistory()
  } catch (error) {
    console.error('Execute check failed:', error)
    ElMessage.error('检测失败')
  } finally {
    loading[type] = false
  }
}

const executeAllChecks = async () => {
  loading.all = true
  try {
    const { data } = await qualityCheckApi.checkAll(Number(fileId.value))
    // 更新各项检测结果
    data.forEach((result: any) => {
      switch (result.checkType) {
        case 1: // 真实性
          checks.authenticity = result.checkStatus === 2
          break
        case 2: // 完整性
          checks.integrity = result.checkStatus === 2
          break
        case 3: // 可用性
          checks.usability = result.checkStatus === 2
          break
        case 4: // 安全性
          checks.security = result.checkStatus === 2
          break
      }
    })
    ElMessage.success('全部检测完成')
    loadHistory()
  } catch (error) {
    console.error('Execute all checks failed:', error)
    ElMessage.error('检测失败')
  } finally {
    loading.all = false
  }
}

const loadHistory = async () => {
  try {
    const { data } = await qualityCheckApi.getHistory(Number(fileId.value), {
      current: 1,
      size: 20
    })
    checkHistory.value = data.records
  } catch (error) {
    console.error('Load history failed:', error)
    ElMessage.error('加载检测历史失败')
  }
}

const viewReport = async (row: any) => {
  try {
    const { data } = await qualityCheckApi.getReport(row.id)
    currentReport.value = data
    reportDialogVisible.value = true
  } catch (error) {
    console.error('View report failed:', error)
    ElMessage.error('加载检测报告失败')
  }
}

onMounted(() => {
  loadHistory()
})
</script>

<style scoped>
.quality-check-container {
  padding: 20px;
}

.check-item {
  text-align: center;
  transition: all 0.3s;
}

.check-item.passed {
  border: 2px solid #67c23a;
}

.check-item.failed {
  border: 2px solid #f56c6c;
}

.check-header {
  margin-bottom: 15px;
}

.check-header h3 {
  margin: 10px 0 0 0;
  font-size: 18px;
}

.check-body {
  min-height: 80px;
  margin-bottom: 15px;
}

.check-result {
  font-weight: bold;
  font-size: 16px;
  margin-top: 10px;
}

.all-check {
  text-align: center;
  padding: 30px 0;
}

.all-check h3 {
  margin-bottom: 10px;
}

.all-check p {
  color: #909399;
  margin-bottom: 20px;
}

.report-content {
  padding: 10px;
}
</style>
