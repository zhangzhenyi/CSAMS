<template>
  <div class="dashboard-container">
    <el-row :gutter="20">
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <el-icon :size="40" color="#409eff"><Document /></el-icon>
            <div class="stat-info">
              <div class="stat-value">1,234</div>
              <div class="stat-label">档案总数</div>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <el-icon :size="40" color="#67c23a"><FolderOpened /></el-icon>
            <div class="stat-info">
              <div class="stat-value">456</div>
              <div class="stat-label">案卷数量</div>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <el-icon :size="40" color="#e6a23c"><Clock /></el-icon>
            <div class="stat-info">
              <div class="stat-value">78</div>
              <div class="stat-label">待移交</div>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <el-icon :size="40" color="#f56c6c"><Warning /></el-icon>
            <div class="stat-info">
              <div class="stat-value">12</div>
              <div class="stat-label">四性检测未通过</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>档案类型分布</span>
          </template>
          <div style="height: 300px; display: flex; align-items: center; justify-content: center; color: #909399;">
            图表组件待集成
          </div>
        </el-card>
      </el-col>

      <el-col :span="12">
        <el-card>
          <template #header>
            <span>最近操作记录</span>
          </template>
          <el-timeline>
            <el-timeline-item timestamp="2026-02-02 10:30" placement="top">
              <el-card>
                <h4>上传质检档案</h4>
                <p>用户: 管理员</p>
              </el-card>
            </el-timeline-item>
            <el-timeline-item timestamp="2026-02-02 09:15" placement="top">
              <el-card>
                <h4>完成四性检测</h4>
                <p>用户: 施工管理员</p>
              </el-card>
            </el-timeline-item>
            <el-timeline-item timestamp="2026-02-02 08:00" placement="top">
              <el-card>
                <h4>新建案卷</h4>
                <p>用户: 项目总工</p>
              </el-card>
            </el-timeline-item>
          </el-timeline>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { Document, FolderOpened, Clock, Warning } from '@element-plus/icons-vue'
</script>

<style scoped>
.dashboard-container {
  padding: 20px;
}

.stat-card {
  cursor: pointer;
  transition: all 0.3s;
}

.stat-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.stat-content {
  display: flex;
  align-items: center;
  gap: 20px;
}

.stat-info {
  flex: 1;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
  color: #303133;
}

.stat-label {
  font-size: 14px;
  color: #909399;
  margin-top: 5px;
}
</style>
