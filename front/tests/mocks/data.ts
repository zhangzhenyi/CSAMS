/**
 * Mock 数据定义
 */

import { mockResponse } from '../utils/test-helpers'

// 用户相关 Mock 数据
export const mockUsers = [
  {
    id: '1',
    username: 'admin',
    realName: '系统管理员',
    email: 'admin@example.com',
    phone: '13800138000',
    deptId: '1',
    deptName: '技术部',
    roleId: '1',
    roleName: '管理员',
    status: 1,
    createdAt: '2024-01-01T00:00:00Z'
  },
  {
    id: '2',
    username: 'user001',
    realName: '张三',
    email: 'zhangsan@example.com',
    phone: '13800138001',
    deptId: '2',
    deptName: '档案部',
    roleId: '2',
    roleName: '普通用户',
    status: 1,
    createdAt: '2024-01-02T00:00:00Z'
  }
]

export const mockUserLogin = {
  username: 'admin',
  password: '123456'
}

export const mockUserLoginResponse = {
  token: 'mock-jwt-token-123456789',
  userInfo: mockUsers[0]
}

// 档案相关 Mock 数据
export const mockArchives = [
  {
    id: '1',
    archiveNo: 'AR-2024-001',
    projectName: '城市花园一期工程',
    archiveType: '施工图',
    createBy: 'admin',
    createTime: '2024-01-15T10:00:00Z',
    status: 1,
    remark: ''
  },
  {
    id: '2',
    archiveNo: 'AR-2024-002',
    projectName: '智慧小区建设项目',
    archiveType: '竣工图',
    createBy: 'user001',
    createTime: '2024-01-16T14:30:00Z',
    status: 1,
    remark: '重要档案'
  }
]

export const mockArchiveTypes = [
  { id: '1', typeName: '施工图', description: '建筑工程施工图纸' },
  { id: '2', typeName: '竣工图', description: '建筑工程竣工图纸' },
  { id: '3', typeName: '验收报告', description: '工程验收相关报告' }
]

// 工程部位相关 Mock 数据
export const mockParts = [
  {
    id: '1',
    partName: '主体结构',
    parentId: '0',
    level: 1,
    sort: 1,
    description: '建筑物主体结构部分'
  },
  {
    id: '2',
    partName: '地基基础',
    parentId: '1',
    level: 2,
    sort: 1,
    description: '建筑物地基基础部分'
  }
]

// 质量问题相关 Mock 数据
export const mockQualityIssues = [
  {
    id: '1',
    issueNo: 'QI-2024-001',
    projectId: '1',
    issueType: '质量缺陷',
    severity: '一般',
    description: '墙面存在裂缝',
    discoveryDate: '2024-01-20T10:00:00Z',
    status: 1,
    handler: 'admin'
  }
]

// 部门相关 Mock 数据
export const mockDepts = [
  {
    id: '1',
    deptName: '技术部',
    parentId: '0',
    leader: '李经理',
    phone: '13800138000'
  },
  {
    id: '2',
    deptName: '档案部',
    parentId: '0',
    leader: '王主任',
    phone: '13800138001'
  }
]

// 角色相关 Mock 数据
export const mockRoles = [
  {
    id: '1',
    roleName: '管理员',
    roleCode: 'admin',
    description: '系统管理员，拥有所有权限'
  },
  {
    id: '2',
    roleName: '普通用户',
    roleCode: 'user',
    description: '普通用户，只能查看和编辑自己的数据'
  }
]

// API 响应 Mock
export const mockApiSuccess = <T>(data: T) => {
  return mockResponse({
    code: 200,
    message: 'success',
    data
  })
}

export const mockApiError = (message = '请求失败', code = 500) => {
  return mockResponse({
    code,
    message,
    data: null
  })
}
