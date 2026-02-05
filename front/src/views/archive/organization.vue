<template>
  <div class="archive-organization-container">
    <el-card>
      <el-alert
        title="档案整理功能"
        type="info"
        description="在此页面进行档案的组卷、立卷、编目等整理操作"
        :closable="false"
        style="margin-bottom: 20px"
      />

      <div class="organization-steps">
        <el-steps :active="activeStep" finish-status="success" align-center>
          <el-step title="选择案卷" description="选择待整理的案卷" />
          <el-step title="整理文件" description="调整文件顺序和属性" />
          <el-step title="编目录入" description="填写目录信息" />
          <el-step title="生成目录" description="生成卷内目录" />
        </el-steps>
      </div>

      <div class="organization-content">
        <!-- 步骤1: 选择案卷 -->
        <div v-if="activeStep === 0" class="step-content">
          <el-table :data="volumes" border stripe @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" />
            <el-table-column prop="volumeNo" label="案卷号" width="150" />
            <el-table-column prop="volumeTitle" label="案卷标题" min-width="200" />
            <el-table-column prop="fileCount" label="文件数" width="80" align="center" />
            <el-table-column prop="status" label="状态" width="100">
              <template #default="{ row }">
                <el-tag type="warning">待整理</el-tag>
              </template>
            </el-table-column>
          </el-table>
          <div class="step-actions">
            <el-button type="primary" :disabled="selectedVolumes.length === 0" @click="nextStep">
              下一步
            </el-button>
          </div>
        </div>

        <!-- 步骤2: 整理文件 -->
        <div v-else-if="activeStep === 1" class="step-content">
          <el-table :data="files" border stripe>
            <el-table-column type="index" label="序号" width="80" align="center" />
            <el-table-column prop="fileTitle" label="文件标题" min-width="250" />
            <el-table-column prop="responsible" label="责任者" width="120" />
            <el-table-column prop="fileDate" label="文件日期" width="120" />
            <el-table-column prop="pageCount" label="页数" width="80" align="center" />
            <el-table-column label="操作" width="150">
              <template #default="{ row, $index }">
                <el-button type="primary" link :disabled="$index === 0" @click="moveUp($index)">
                  上移
                </el-button>
                <el-button type="primary" link :disabled="$index === files.length - 1" @click="moveDown($index)">
                  下移
                </el-button>
              </template>
            </el-table-column>
          </el-table>
          <div class="step-actions">
            <el-button @click="prevStep">上一步</el-button>
            <el-button type="primary" @click="nextStep">下一步</el-button>
          </div>
        </div>

        <!-- 步骤3: 编目录入 -->
        <div v-else-if="activeStep === 2" class="step-content">
          <el-form :model="catalogForm" label-width="120px">
            <el-form-item label="案卷号">
              <el-input v-model="catalogForm.volumeNo" disabled />
            </el-form-item>
            <el-form-item label="案卷标题">
              <el-input v-model="catalogForm.volumeTitle" disabled />
            </el-form-item>
            <el-form-item label="起止日期">
              <el-date-picker
                v-model="catalogForm.dateRange"
                type="daterange"
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                style="width: 100%"
              />
            </el-form-item>
            <el-form-item label="保管期限">
              <el-select v-model="catalogForm.retentionCode" style="width: 100%">
                <el-option label="永久" value="Y" />
                <el-option label="长期" value="C" />
                <el-option label="短期" value="D" />
              </el-select>
            </el-form-item>
            <el-form-item label="密级">
              <el-select v-model="catalogForm.securityCode" style="width: 100%">
                <el-option label="公开" value="0" />
                <el-option label="内部" value="1" />
                <el-option label="秘密" value="2" />
                <el-option label="机密" value="3" />
              </el-select>
            </el-form-item>
          </el-form>
          <div class="step-actions">
            <el-button @click="prevStep">上一步</el-button>
            <el-button type="primary" @click="nextStep">下一步</el-button>
          </div>
        </div>

        <!-- 步骤4: 生成目录 -->
        <div v-else-if="activeStep === 3" class="step-content">
          <div class="catalog-preview">
            <h3>卷内文件目录</h3>
            <table class="catalog-table">
              <thead>
                <tr>
                  <th>序号</th>
                  <th>文件编号</th>
                  <th>责任者</th>
                  <th>文件题名</th>
                  <th>日期</th>
                  <th>页号</th>
                  <th>备注</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="(file, index) in files" :key="index">
                  <td>{{ index + 1 }}</td>
                  <td>{{ file.fileNo }}</td>
                  <td>{{ file.responsible }}</td>
                  <td>{{ file.fileTitle }}</td>
                  <td>{{ file.fileDate }}</td>
                  <td>{{ file.pageNo }}</td>
                  <td></td>
                </tr>
              </tbody>
            </table>
          </div>
          <div class="step-actions">
            <el-button @click="prevStep">上一步</el-button>
            <el-button type="primary" @click="handleComplete">完成整理</el-button>
          </div>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { archiveApi } from '@/api/archive'

const activeStep = ref(0)
const selectedVolumes = ref<any[]>([])
const volumes = ref<any[]>([])
const files = ref<any[]>([])
const currentVolume = ref<any>(null)

const catalogForm = reactive({
  volumeNo: '',
  volumeTitle: '',
  dateRange: [],
  retentionCode: 'C',
  securityCode: '1'
})

// 加载待整理的案卷
const loadVolumes = async () => {
  try {
    const { data } = await archiveApi.volume.page({
      current: 1,
      size: 100,
      status: 0 // 待整理状态
    })
    volumes.value = data.records
  } catch (error) {
    console.error('Load volumes failed:', error)
    ElMessage.error('加载案卷失败')
  }
}

// 加载案卷文件
const loadFiles = async (volumeId: number) => {
  try {
    const { data } = await archiveApi.volume.getFiles(volumeId)
    files.value = data
  } catch (error) {
    console.error('Load files failed:', error)
    ElMessage.error('加载文件失败')
  }
}

const handleSelectionChange = (selection: any[]) => {
  selectedVolumes.value = selection
}

const nextStep = async () => {
  if (activeStep.value < 3) {
    if (activeStep.value === 0 && selectedVolumes.value.length > 0) {
      // 选择了案卷，加载文件
      currentVolume.value = selectedVolumes.value[0]
      catalogForm.volumeNo = currentVolume.value.volumeNo
      catalogForm.volumeTitle = currentVolume.value.volumeTitle
      catalogForm.retentionCode = currentVolume.value.retentionCode
      catalogForm.securityCode = currentVolume.value.securityCode
      await loadFiles(currentVolume.value.id)
    } else if (activeStep.value === 1 && currentVolume.value) {
      // 更新文件顺序
      try {
        const fileIds = files.value.map(file => file.id)
        await archiveApi.volume.updateFileOrder(currentVolume.value.id, fileIds)
      } catch (error) {
        console.error('Update file order failed:', error)
        ElMessage.error('更新文件顺序失败')
      }
    }
    activeStep.value++
  }
}

const prevStep = () => {
  if (activeStep.value > 0) {
    activeStep.value--
  }
}

const moveUp = (index: number) => {
  if (index > 0) {
    const temp = files.value[index]
    files.value[index] = files.value[index - 1]
    files.value[index - 1] = temp
  }
}

const moveDown = (index: number) => {
  if (index < files.value.length - 1) {
    const temp = files.value[index]
    files.value[index] = files.value[index + 1]
    files.value[index + 1] = temp
  }
}

const handleComplete = async () => {
  if (currentVolume.value) {
    try {
      await archiveApi.volume.completeOrganization(currentVolume.value.id)
      ElMessage.success('档案整理完成！')
      activeStep.value = 0
      selectedVolumes.value = []
      files.value = []
      currentVolume.value = null
      await loadVolumes()
    } catch (error) {
      console.error('Complete organization failed:', error)
      ElMessage.error('完成整理失败')
    }
  }
}

onMounted(() => {
  loadVolumes()
})
</script>

<style scoped>
.archive-organization-container {
  padding: 20px;
}

.organization-steps {
  margin: 30px 0;
}

.step-content {
  margin-top: 30px;
  min-height: 400px;
}

.step-actions {
  margin-top: 30px;
  text-align: center;
}

.catalog-preview {
  padding: 20px;
  background: #fff;
}

.catalog-preview h3 {
  text-align: center;
  margin-bottom: 20px;
}

.catalog-table {
  width: 100%;
  border-collapse: collapse;
}

.catalog-table th,
.catalog-table td {
  border: 1px solid #dcdfe6;
  padding: 10px;
  text-align: center;
}

.catalog-table th {
  background: #f5f7fa;
  font-weight: bold;
}
</style>
