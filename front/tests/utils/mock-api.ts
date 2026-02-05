import { vi } from 'vitest'

/**
 * Mock API响应
 */
export const mockApiSuccess = (data: any, code = 200, msg = '操作成功') => {
  return Promise.resolve({
    code,
    msg,
    data
  })
}

export const mockApiError = (code: number, msg: string) => {
  return Promise.resolve({
    code,
    msg,
    data: null
  })
}

export const mockApiFailure = (error: Error) => {
  return Promise.reject(error)
}

/**
 * Mock用户数据
 */
export const mockUsers = [
  {
    id: 1,
    userName: 'admin',
    realName: '系统管理员',
    phone: '13800138000',
    email: 'admin@example.com',
    deptId: 1,
    position: '系统管理员',
    status: 1
  },
  {
    id: 2,
    userName: 'project_chief',
    realName: '项目总工',
    phone: '13800138001',
    email: 'chief@example.com',
    deptId: 1,
    position: '项目总工',
    status: 1
  },
  {
    id: 3,
    userName: 'construction_mgr',
    realName: '施工管理员',
    phone: '13800138002',
    email: 'construction@example.com',
    deptId: 2,
    position: '施工管理员',
    status: 1
  }
]

/**
 * Mock档案数据
 */
export const mockArchives = [
  {
    id: 1,
    archiveCode: 'A001',
    archiveTitle: '质检档案-001',
    archiveType: 'QUALITY',
    projectYear: '2024',
    fondsId: 1,
    status: 1,
    createTime: '2024-01-01 10:00:00'
  },
  {
    id: 2,
    archiveCode: 'A002',
    archiveTitle: '试验档案-001',
    archiveType: 'TEST',
    projectYear: '2024',
    fondsId: 1,
    status: 1,
    createTime: '2024-01-02 14:30:00'
  }
]

/**
 * Mock菜单数据
 */
export const mockMenus = [
  {
    id: 1,
    menuName: '控制台',
    path: '/dashboard',
    icon: 'Dashboard',
    parentId: 0,
    sortOrder: 1,
    permission: ''
  },
  {
    id: 2,
    menuName: '档案管理',
    path: '/archive',
    icon: 'Document',
    parentId: 0,
    sortOrder: 2,
    permission: ''
  },
  {
    id: 3,
    menuName: '档案收集',
    path: '/archive/collection',
    icon: 'Folder',
    parentId: 2,
    sortOrder: 1,
    permission: 'archive:collection'
  },
  {
    id: 4,
    menuName: '档案整理',
    path: '/archive/organization',
    icon: 'DocumentChecked',
    parentId: 2,
    sortOrder: 2,
    permission: 'archive:organization'
  },
  {
    id: 5,
    menuName: '四性检测',
    path: '/test/execute',
    icon: 'CircleCheck',
    parentId: 0,
    sortOrder: 3,
    permission: 'test:execute'
  },
  {
    id: 6,
    menuName: '质量追溯',
    path: '/traceability',
    icon: 'Location',
    parentId: 0,
    sortOrder: 4,
    permission: 'traceability:view'
  }
]

/**
 * Mock统计数据
 */
export const mockStats = {
  archiveCount: 1523,
  volumeCount: 456,
  fileCount: 1067,
  checkRate: 98.5,
  todayCount: 15,
  weekCount: 87,
  monthCount: 234
}

/**
 * Mock工程部位树
 */
export const mockProjectParts = [
  {
    id: 1,
    partCode: 'S1',
    partName: '标段1',
    partType: 'section',
    parentId: 0,
    children: [
      {
        id: 2,
        partCode: 'U1',
        partName: '单位工程1',
        partType: 'unit',
        parentId: 1,
        children: [
          {
            id: 3,
            partCode: 'P1',
            partName: '分部工程1',
            partType: 'part',
            parentId: 2,
            children: [
              {
                id: 4,
                partCode: 'I1',
                partName: '分项工程1',
                partType: 'item',
                parentId: 3,
                children: [
                  {
                    id: 5,
                    partCode: 'B1',
                    partName: '检验批1',
                    partType: 'batch',
                    parentId: 4
                  }
                ]
              }
            ]
          }
        ]
      }
    ]
  }
]

/**
 * Mock检测任务
 */
export const mockCheckTasks = [
  {
    id: 1,
    taskName: '质检档案四性检测',
    taskType: 'ALL',
    archiveCount: 156,
    checkAuthenticity: true,
    checkIntegrity: true,
    checkAvailability: true,
    checkSecurity: true,
    status: 'COMPLETED',
    createTime: '2024-01-15 10:00:00',
    completeTime: '2024-01-15 10:05:00',
    result: {
      authenticityRate: 100,
      integrityRate: 99.5,
      availabilityRate: 98.0,
      securityRate: 100,
      totalRate: 99.4
    }
  },
  {
    id: 2,
    taskName: '试验档案四性检测',
    taskType: 'ALL',
    archiveCount: 234,
    checkAuthenticity: true,
    checkIntegrity: true,
    checkAvailability: true,
    checkSecurity: true,
    status: 'IN_PROGRESS',
    createTime: '2024-01-16 14:00:00',
    completeTime: null,
    result: null
  }
]
