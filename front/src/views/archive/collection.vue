<template>
  <div class="archive-collection-container">
    <el-card>
      <!-- 搜索表单 -->
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="案卷号">
          <el-input v-model="searchForm.volumeNo" placeholder="请输入案卷号" clearable />
        </el-form-item>
        <el-form-item label="案卷标题">
          <el-input v-model="searchForm.volumeTitle" placeholder="请输入案卷标题" clearable />
        </el-form-item>
        <el-form-item label="档案类型">
          <el-select v-model="searchForm.typeId" placeholder="请选择" clearable style="width: 200px">
            <el-option label="全部" :value="null" />
            <el-option
              v-for="type in archiveTypes"
              :key="type.id"
              :label="type.typeName"
              :value="type.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择" clearable style="width: 150px">
            <el-option label="全部" :value="null" />
            <el-option label="待整理" :value="0" />
            <el-option label="已整理" :value="1" />
            <el-option label="已移交" :value="2" />
            <el-option label="已归档" :value="3" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="handleReset">重置</el-button>
          <el-button type="primary" @click="handleAdd">新建案卷</el-button>
        </el-form-item>
      </el-form>

      <!-- 数据表格 -->
      <el-table :data="tableData" border stripe>
        <el-table-column type="selection" width="55" />
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="volumeNo" label="案卷号" width="150" />
        <el-table-column prop="volumeTitle" label="案卷标题" min-width="200" show-overflow-tooltip />
        <el-table-column prop="year" label="年度" width="80" />
        <el-table-column prop="section" label="标段" width="100" />
        <el-table-column prop="unitProject" label="单位工程" width="150" show-overflow-tooltip />
        <el-table-column prop="fileCount" label="文件数" width="80" align="center" />
        <el-table-column prop="pageCount" label="页数" width="80" align="center" />
        <el-table-column prop="status" label="状态" width="90">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="archiveDate" label="归档日期" width="120" />
        <el-table-column label="操作" width="280" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link @click="handleView(row)">查看</el-button>
            <el-button type="primary" link @click="handleEdit(row)">编辑</el-button>
            <el-button type="primary" link @click="handleUpload(row)">上传文件</el-button>
            <el-button type="danger" link @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <el-pagination
        v-model:current-page="pagination.current"
        v-model:page-size="pagination.size"
        :total="pagination.total"
        :page-sizes="[10, 20, 50, 100]"
        layout="total, sizes, prev, pager, next, jumper"
        @current-change="handlePageChange"
        @size-change="handleSizeChange"
      />
    </el-card>

    <!-- 新增/编辑对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="dialogTitle"
      width="800px"
      @close="handleDialogClose"
    >
      <el-form ref="formRef" :model="formData" :rules="formRules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="案卷号" prop="volumeNo">
              <el-input v-model="formData.volumeNo" placeholder="系统自动生成" disabled />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="年度" prop="year">
              <el-input v-model="formData.year" placeholder="请输入年度" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="案卷标题" prop="volumeTitle">
          <el-input v-model="formData.volumeTitle" placeholder="请输入案卷标题" />
        </el-form-item>

        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="保管期限" prop="retentionCode">
              <el-select v-model="formData.retentionCode" placeholder="请选择" style="width: 100%">
                <el-option label="永久" value="Y" />
                <el-option label="长期" value="C" />
                <el-option label="短期" value="D" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="密级" prop="securityCode">
              <el-select v-model="formData.securityCode" placeholder="请选择" style="width: 100%">
                <el-option label="公开" value="0" />
                <el-option label="内部" value="1" />
                <el-option label="秘密" value="2" />
                <el-option label="机密" value="3" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="档案类型" prop="typeId">
              <el-select v-model="formData.typeId" placeholder="请选择" style="width: 100%">
                <el-option
                  v-for="type in archiveTypes"
                  :key="type.id"
                  :label="type.typeName"
                  :value="type.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="标段" prop="section">
              <el-input v-model="formData.section" placeholder="请输入标段" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="单位工程" prop="unitProject">
              <el-input v-model="formData.unitProject" placeholder="请输入单位工程" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="分部工程" prop="divisionProject">
              <el-input v-model="formData.divisionProject" placeholder="请输入分部工程" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="分项工程" prop="itemProject">
              <el-input v-model="formData.itemProject" placeholder="请输入分项工程" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="备注" prop="remark">
          <el-input
            v-model="formData.remark"
            type="textarea"
            :rows="3"
            placeholder="请输入备注"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>

    <!-- 文件上传对话框 -->
    <el-dialog v-model="uploadDialogVisible" title="上传文件" width="600px">
      <el-upload
        drag
        action="/api/file/upload"
        multiple
        :headers="uploadHeaders"
        :on-success="handleUploadSuccess"
        :on-error="handleUploadError"
      >
        <el-icon class="el-icon--upload"><UploadFilled /></el-icon>
        <div class="el-upload__text">
          拖拽文件到此处或 <em>点击上传</em>
        </div>
        <template #tip>
          <div class="el-upload__tip">
            支持PDF、DOC、DOCX、XLS、XLSX、JPG、PNG格式，单个文件不超过100MB
          </div>
        </template>
      </el-upload>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import { UploadFilled } from '@element-plus/icons-vue'
import { archiveApi } from '@/api/archive'

const formRef = ref<FormInstance>()
const tableData = ref<any[]>([])
const archiveTypes = ref<any[]>([])
const dialogVisible = ref(false)
const dialogTitle = ref('新建案卷')
const uploadDialogVisible = ref(false)
const currentVolume = ref<any>(null)

const searchForm = reactive({
  volumeNo: '',
  volumeTitle: '',
  typeId: null,
  status: null
})

const pagination = reactive({
  current: 1,
  size: 10,
  total: 0
})

const formData = reactive({
  id: 0,
  volumeNo: '',
  volumeTitle: '',
  year: '',
  retentionCode: '',
  securityCode: '',
  typeId: null,
  section: '',
  unitProject: '',
  divisionProject: '',
  itemProject: '',
  remark: ''
})

const formRules: FormRules = {
  volumeTitle: [{ required: true, message: '请输入案卷标题', trigger: 'blur' }],
  year: [{ required: true, message: '请输入年度', trigger: 'blur' }],
  retentionCode: [{ required: true, message: '请选择保管期限', trigger: 'change' }],
  securityCode: [{ required: true, message: '请选择密级', trigger: 'change' }],
  typeId: [{ required: true, message: '请选择档案类型', trigger: 'change' }]
}

const uploadHeaders = {
  Authorization: `Bearer ${localStorage.getItem('token')}`
}

// 加载档案类型
const loadArchiveTypes = async () => {
  try {
    const { data } = await archiveApi.type.page({ current: 1, size: 100 })
    archiveTypes.value = data.records
  } catch (error) {
    console.error('Load archive types failed:', error)
  }
}

// 加载数据
const loadData = async () => {
  try {
    const { data } = await archiveApi.volume.page({
      current: pagination.current,
      size: pagination.size,
      ...searchForm
    })
    tableData.value = data.records
    pagination.total = data.total
  } catch (error) {
    console.error('Load data failed:', error)
    ElMessage.error('加载数据失败')
  }
}

// 状态类型
const getStatusType = (status: number) => {
  const types = { 0: 'info', 1: 'success', 2: 'warning', 3: 'primary' }
  return types[status] || 'info'
}

// 状态文本
const getStatusText = (status: number) => {
  const texts = { 0: '待整理', 1: '已整理', 2: '已移交', 3: '已归档' }
  return texts[status] || '未知'
}

const handleSearch = () => {
  pagination.current = 1
  loadData()
}

const handleReset = () => {
  searchForm.volumeNo = ''
  searchForm.volumeTitle = ''
  searchForm.typeId = null
  searchForm.status = null
  handleSearch()
}

const handleAdd = () => {
  dialogTitle.value = '新建案卷'
  dialogVisible.value = true
}

const handleView = async (row: any) => {
  try {
    const { data } = await archiveApi.volume.getById(row.id)
    Object.assign(formData, data)
    dialogTitle.value = '查看案卷'
    dialogVisible.value = true
  } catch (error) {
    console.error('View failed:', error)
    ElMessage.error('查看失败')
  }
}

const handleEdit = (row: any) => {
  dialogTitle.value = '编辑案卷'
  Object.assign(formData, row)
  dialogVisible.value = true
}

const handleUpload = (row: any) => {
  currentVolume.value = row
  uploadDialogVisible.value = true
}

const handleDelete = async (row: any) => {
  try {
    await ElMessageBox.confirm('确定要删除该案卷吗?', '提示', {
      type: 'warning'
    })
    await archiveApi.volume.delete(row.id)
    ElMessage.success('删除成功')
    loadData()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('Delete failed:', error)
      ElMessage.error('删除失败')
    }
  }
}

const handleSubmit = async () => {
  if (!formRef.value) return
  await formRef.value.validate(async (valid) => {
    if (!valid) return
    try {
      if (formData.id === 0) {
        // 生成卷号
        const { data } = await archiveApi.volume.generateVolumeNo(formData.year)
        formData.volumeNo = data.volumeNo
        formData.fileCount = 0
        formData.pageCount = 0
        formData.status = 0
        await archiveApi.volume.add(formData)
      } else {
        await archiveApi.volume.update(formData)
      }
      ElMessage.success('保存成功')
      dialogVisible.value = false
      loadData()
    } catch (error) {
      console.error('Submit failed:', error)
      ElMessage.error('保存失败')
    }
  })
}

const handleDialogClose = () => {
  formRef.value?.resetFields()
}

const handleUploadSuccess = (response: any) => {
  ElMessage.success('上传成功')
}

const handleUploadError = () => {
  ElMessage.error('上传失败')
}

const handlePageChange = () => {
  loadData()
}

const handleSizeChange = () => {
  pagination.current = 1
  loadData()
}

onMounted(() => {
  loadArchiveTypes()
  loadData()
})
</script>

<style scoped>
.archive-collection-container {
  padding: 20px;
}

.search-form {
  margin-bottom: 20px;
}

.el-pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>
