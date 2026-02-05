<template>
  <div class="timeline-container">
    <el-card>
      <el-timeline>
        <el-timeline-item
          v-for="(item, index) in timelineData"
          :key="index"
          :timestamp="item.date"
          placement="top"
          size="large"
          type="primary"
        >
          <el-card class="timeline-card">
            <div class="timeline-header">
              <h3>{{ item.title }}</h3>
              <el-tag type="info">{{ item.archiveCount }} 份档案</el-tag>
            </div>
            <p class="timeline-description">{{ item.description }}</p>
            <el-button type="primary" link @click="handleViewArchives(item)">
              查看相关档案
            </el-button>
          </el-card>
        </el-timeline-item>
      </el-timeline>
    </el-card>

    <!-- 档案列表对话框 -->
    <el-dialog v-model="archiveDialogVisible" title="相关档案" width="800px">
      <el-table :data="relatedArchives" border stripe>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="fileNo" label="文件编号" width="120" />
        <el-table-column prop="fileTitle" label="文件标题" min-width="200" show-overflow-tooltip />
        <el-table-column prop="responsible" label="责任者" width="100" />
        <el-table-column prop="fileDate" label="文件日期" width="120" />
        <el-table-column label="操作" width="150">
          <template #default="{ row }">
            <el-button type="primary" link @click="handleView(row)">查看</el-button>
            <el-button type="primary" link @click="handleDownload(row)">下载</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'

const projectId = ref(1) // TODO: 从路由参数获取
const archiveDialogVisible = ref(false)
const relatedArchives = ref<any[]>([])

const timelineData = ref([
  {
    date: '2026-01-10',
    title: '土方开挖完成',
    description: '1号楼土方开挖完成，包括挖土、清底、放坡等工作',
    archiveCount: 5
  },
  {
    date: '2026-01-15',
    title: '基础验槽',
    description: '1号楼基础验槽通过，设计单位、监理单位、施工单位共同参与',
    archiveCount: 3
  },
  {
    date: '2026-01-20',
    title: '混凝土浇筑',
    description: '1号楼基础混凝土浇筑完成，混凝土强度等级C30',
    archiveCount: 8
  },
  {
    date: '2026-01-25',
    title: '质量检测',
    description: '基础工程质量检测完成，检测项目包括承载力、压实度等',
    archiveCount: 6
  },
  {
    date: '2026-02-01',
    title: '基础验收',
    description: '地基与基础分部工程验收通过',
    archiveCount: 12
  }
])

// 加载时间轴数据
const loadTimeline = async () => {
  try {
    // TODO: 调用接口
    // const { data } = await projectPartApi.getTimeline(projectId.value)
    ElMessage.success('时间轴数据加载成功')
  } catch (error) {
    ElMessage.error('加载时间轴失败')
  }
}

// 查看相关档案
const handleViewArchives = (item: any) => {
  archiveDialogVisible.value = true
  // 模拟数据
  relatedArchives.value = [
    {
      id: 1,
      fileNo: '001',
      fileTitle: '土方开挖检验记录',
      responsible: '张三',
      fileDate: item.date,
      pageCount: 5
    },
    {
      id: 2,
      fileNo: '002',
      fileTitle: '基础验槽记录',
      responsible: '李四',
      fileDate: item.date,
      pageCount: 3
    }
  ]
}

const handleView = (row: any) => {
  ElMessage.info('查看功能待实现')
}

const handleDownload = (row: any) => {
  ElMessage.info('下载功能待实现')
}

onMounted(() => {
  loadTimeline()
})
</script>

<style scoped>
.timeline-container {
  padding: 20px;
}

.timeline-card {
  margin-bottom: 10px;
}

.timeline-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}

.timeline-header h3 {
  margin: 0;
  font-size: 18px;
}

.timeline-description {
  color: #606266;
  margin: 10px 0;
  line-height: 1.6;
}
</style>
