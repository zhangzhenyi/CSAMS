<template>
  <div class="traceability-container">
    <el-row :gutter="20">
      <!-- 左侧：工程部位树 -->
      <el-col :span="8">
        <el-card>
          <template #header>
            <span>工程部位</span>
          </template>
          <el-tree
            :data="projectPartTree"
            :props="treeProps"
            node-key="id"
            @node-click="handleNodeClick"
            default-expand-all
          >
            <template #default="{ node, data }">
              <span class="tree-node">
                <el-icon><Folder /></el-icon>
                <span>{{ node.label }}</span>
                <el-tag v-if="data.archiveCount" size="small" type="info">
                  {{ data.archiveCount }}
                </el-tag>
              </span>
            </template>
          </el-tree>
        </el-card>
      </el-col>

      <!-- 右侧：档案列表 -->
      <el-col :span="16">
        <el-card>
          <template #header>
            <span>档案列表</span>
            <el-tag v-if="selectedPart" style="margin-left: 10px">
              {{ selectedPart }}
            </el-tag>
          </template>
          <el-table :data="archives" border stripe>
            <el-table-column prop="id" label="ID" width="80" />
            <el-table-column prop="fileNo" label="文件编号" width="120" />
            <el-table-column prop="fileTitle" label="文件标题" min-width="200" show-overflow-tooltip />
            <el-table-column prop="responsible" label="责任者" width="100" />
            <el-table-column prop="fileDate" label="文件日期" width="120" />
            <el-table-column prop="pageCount" label="页数" width="80" align="center" />
            <el-table-column label="操作" width="150">
              <template #default="{ row }">
                <el-button type="primary" link @click="handleView(row)">查看</el-button>
                <el-button type="primary" link @click="handleDownload(row)">下载</el-button>
              </template>
            </el-table-column>
          </el-table>
          <el-empty v-if="archives.length === 0" description="请选择工程部位查看档案" />
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { Folder } from '@element-plus/icons-vue'

const projectId = ref(1) // TODO: 从路由参数或状态管理获取
const selectedPart = ref('')
const projectPartTree = ref<any[]>([])
const archives = ref<any[]>([])

const treeProps = {
  children: 'children',
  label: 'name'
}

// 加载工程部位树
const loadProjectPartTree = async () => {
  try {
    // TODO: 调用接口
    // const { data } = await projectPartApi.getTree(projectId.value)
    
    // 模拟数据
    projectPartTree.value = [
      {
        id: '1',
        name: '一标段',
        type: 'section',
        archiveCount: 120,
        children: [
          {
            id: '1-1',
            name: '1号楼',
            type: 'unit',
            archiveCount: 80,
            children: [
              {
                id: '1-1-1',
                name: '地基与基础',
                type: 'division',
                archiveCount: 45,
                children: [
                  {
                    id: '1-1-1-1',
                    name: '土方工程',
                    type: 'item',
                    archiveCount: 15,
                    children: [
                      { id: '1-1-1-1-1', name: '土方开挖检验批', type: 'batch', archiveCount: 8 },
                      { id: '1-1-1-1-2', name: '土方回填检验批', type: 'batch', archiveCount: 7 }
                    ]
                  }
                ]
              }
            ]
          }
        ]
      }
    ]
  } catch (error) {
    ElMessage.error('加载工程部位树失败')
  }
}

// 节点点击事件
const handleNodeClick = (data: any) => {
  selectedPart.value = data.name
  loadArchives(data)
}

// 加载档案
const loadArchives = async (node: any) => {
  try {
    // TODO: 调用接口
    // const { data } = await projectPartApi.getArchives({...})
    
    // 模拟数据
    archives.value = [
      {
        id: 1,
        fileNo: '001',
        fileTitle: '土方开挖检验记录',
        responsible: '张三',
        fileDate: '2026-01-10',
        pageCount: 5
      },
      {
        id: 2,
        fileNo: '002',
        fileTitle: '土方开挖照片',
        responsible: '李四',
        fileDate: '2026-01-10',
        pageCount: 12
      },
      {
        id: 3,
        fileNo: '003',
        fileTitle: '土方回填检验记录',
        responsible: '王五',
        fileDate: '2026-01-12',
        pageCount: 4
      }
    ]
  } catch (error) {
    ElMessage.error('加载档案失败')
  }
}

const handleView = (row: any) => {
  ElMessage.info('查看功能待实现')
}

const handleDownload = (row: any) => {
  ElMessage.info('下载功能待实现')
}

onMounted(() => {
  loadProjectPartTree()
})
</script>

<style scoped>
.traceability-container {
  padding: 20px;
}

.tree-node {
  display: flex;
  align-items: center;
  gap: 8px;
  flex: 1;
}

.tree-node .el-tag {
  margin-left: auto;
}
</style>
