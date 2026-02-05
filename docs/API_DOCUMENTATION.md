# 工地电子档案管理系统 - API接口文档

## 文档说明

本文档描述了工地电子档案管理系统的所有RESTful API接口。

**API Base URL**: `http://localhost:8080`

**认证方式**: Bearer Token (JWT)

**Content-Type**: `application/json`

---

## 认证管理

### 1. 用户登录

**接口地址**: `POST /api/auth/login`

**请求参数**:
```json
{
  "username": "admin",
  "password": "Admin@123"
}
```

**响应数据**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "userInfo": {
      "userId": 1,
      "username": "admin",
      "realName": "系统管理员",
      "deptId": 1,
      "deptName": "技术部",
      "roles": ["admin"],
      "permissions": ["*:*:*"]
    }
  }
}
```

### 2. 用户登出

**接口地址**: `POST /api/auth/logout`

**请求头**: `Authorization: Bearer {token}`

**响应数据**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": null
}
```

### 3. 获取当前用户信息

**接口地址**: `GET /api/auth/currentUser`

**请求头**: `Authorization: Bearer {token}`

**响应数据**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "userInfo": {
      "userId": 1,
      "username": "admin",
      "realName": "系统管理员",
      "deptId": 1,
      "deptName": "技术部",
      "roles": ["admin"],
      "permissions": ["*:*:*"]
    }
  }
}
```

### 4. 获取用户菜单树

**接口地址**: `GET /api/auth/menu`

**请求头**: `Authorization: Bearer {token}`

**响应数据**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": [
    {
      "id": 1,
      "menuName": "控制台",
      "parentId": 0,
      "menuType": 1,
      "path": "/dashboard",
      "icon": "Dashboard",
      "sortOrder": 1,
      "children": []
    }
  ]
}
```

---

## 档案类型管理

### 1. 分页查询档案类型

**接口地址**: `GET /api/archiveType/page`

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| current | Long | 否 | 当前页，默认1 |
| size | Long | 否 | 每页大小，默认10 |
| typeName | String | 否 | 类型名称(模糊查询) |

**响应数据**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "records": [
      {
        "id": 1,
        "typeName": "质检档案",
        "typeCode": "ZJ",
        "description": "工程质量检验档案",
        "icon": "document",
        "sortOrder": 1,
        "status": 0
      }
    ],
    "total": 10,
    "size": 10,
    "current": 1,
    "pages": 1
  }
}
```

### 2. 新增档案类型

**接口地址**: `POST /api/archiveType`

**请求参数**:
```json
{
  "typeName": "质检档案",
  "typeCode": "ZJ",
  "description": "工程质量检验档案",
  "icon": "document",
  "sortOrder": 1,
  "status": 0
}
```

**响应数据**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": null
}
```

### 3. 更新档案类型

**接口地址**: `PUT /api/archiveType`

**请求参数**: 同新增

**响应数据**: 同新增

### 4. 删除档案类型

**接口地址**: `DELETE /api/archiveType/{id}`

**响应数据**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": null
}
```

---

## 案卷管理

### 1. 分页查询案卷

**接口地址**: `GET /api/volume/page`

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| current | Long | 否 | 当前页，默认1 |
| size | Long | 否 | 每页大小，默认10 |
| volumeNo | String | 否 | 案卷号(模糊查询) |
| volumeTitle | String | 否 | 案卷标题(模糊查询) |
| typeId | Long | 否 | 档案类型ID |
| status | Integer | 否 | 状态(0待整理 1已整理 2已移交 3已归档) |

**响应数据**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "records": [
      {
        "id": 1,
        "volumeNo": "VOL-001",
        "volumeTitle": "质检档案-地基基础",
        "year": "2026",
        "retentionCode": "C",
        "securityCode": "1",
        "typeId": 1,
        "catalogId": 1,
        "projectId": 1,
        "section": "一标段",
        "unitProject": "1号楼",
        "divisionProject": "地基与基础",
        "itemProject": "土方工程",
        "fileCount": 15,
        "pageCount": 120,
        "archiveDate": "2026-01-10",
        "status": 1,
        "remark": "地基基础分部档案"
      }
    ],
    "total": 50,
    "size": 10,
    "current": 1,
    "pages": 5
  }
}
```

### 2. 创建案卷

**接口地址**: `POST /api/volume`

**请求参数**:
```json
{
  "volumeTitle": "质检档案-地基基础",
  "year": "2026",
  "retentionCode": "C",
  "securityCode": "1",
  "typeId": 1,
  "catalogId": 1,
  "projectId": 1,
  "section": "一标段",
  "unitProject": "1号楼",
  "divisionProject": "地基与基础",
  "itemProject": "土方工程",
  "remark": "地基基础分部档案"
}
```

### 3. 提交案卷

**接口地址**: `POST /api/volume/{id}/submit`

**响应数据**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": null
}
```

---

## 文件上传

### 1. 上传单个文件

**接口地址**: `POST /api/file/upload`

**请求参数**: `multipart/form-data`

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| file | File | 是 | 上传的文件 |

**响应数据**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "filename": "abc123.pdf",
    "originalFilename": "地基基础检验报告.pdf",
    "filePath": "./uploads/abc123.pdf",
    "fileSize": 2048576,
    "fileHash": "d41d8cd98f00b204e9800998ecf8427e",
    "contentType": "application/pdf"
  }
}
```

### 2. 批量上传文件

**接口地址**: `POST /api/file/batchUpload`

**请求参数**: `multipart/form-data`

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| files | File[] | 是 | 上传的文件数组 |

**响应数据**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "totalCount": 5,
    "successCount": 4,
    "failCount": 1
  }
}
```

---

## 四性检测

### 1. 真实性检测

**接口地址**: `POST /api/qualityCheck/authenticity/{fileId}`

**响应数据**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": true
}
```

### 2. 完整性检测

**接口地址**: `POST /api/qualityCheck/integrity/{fileId}`

**响应数据**: 同真实性检测

### 3. 可用性检测

**接口地址**: `POST /api/qualityCheck/usability/{fileId}`

**响应数据**: 同真实性检测。

### 4. 安全性检测

**接口地址**: `POST /api/qualityCheck/security/{fileId}`

**响应数据**: 同真实性检测

### 5. 执行全部四性检测

**接口地址**: `POST /api/qualityCheck/all/{fileId}`

**响应数据**: 同真实性检测

### 6. 查询检测记录

**接口地址**: `GET /api/qualityCheck/history/{fileId}`

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| current | Long | 否 | 当前页，默认1 |
| size | Long | 否 | 每页大小，默认10 |

**响应数据**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "records": [
      {
        "id": 1,
        "fileId": 1,
        "checkType": 1,
        "checkStatus": 2,
        "checkResult": "签名验证: 通过, 哈希验证: 通过",
        "checkTime": "2026-02-02",
        "remark": ""
      }
    ],
    "total": 4,
    "size": 10,
    "current": 1,
    "pages": 1
  }
}
```

---

## 质量追溯

### 1. 获取工程部位树

**接口地址**: `GET /api/projectPart/tree/{projectId}`

**响应数据**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": [
    {
      "id": "1",
      "name": "一标段",
      "type": "section",
      "children": [
        {
          "id": "1-1",
          "name": "1号楼",
          "type": "unit",
          "children": []
        }
      ]
    }
  ]
}
```

### 2. 根据工程部位查询档案

**接口地址**: `GET /api/projectPart/archives`

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| projectId | Long | 是 | 项目ID |
| section | String | 否 | 标段 |
| unitProject | String | 否 | 单位工程 |
| divisionProject | String | 否 | 分部工程 |
| itemProject | String | 否 | 分项工程 |

**响应数据**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": [
    {
      "id": 1,
      "fileNo": "001",
      "fileTitle": "土方开挖检验记录",
      "responsible": "张三",
      "fileDate": "2026-01-10",
      "pageCount": 5
    }
  ]
}
```

### 3. 质量问题追溯

**接口地址**: `GET /api/projectPart/qualityIssue`

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| issueId | String | 否 | 问题ID |
| keywords | String | 否 | 关键词 |

**响应数据**: 同根据工程部位查询档案

### 4. 获取时间轴

**接口地址**: `GET /api/projectPart/timeline/{projectId}`

**响应数据**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": [
    {
      "date": "2026-01-10",
      "title": "土方开挖完成",
      "description": "1号楼土方开挖完成",
      "archiveCount": 5
    }
  ]
}
```

---

## 通用响应格式

所有接口返回的JSON格式统一如下：

```json
{
  "code": 200,           // 状态码，200表示成功
  "msg": "操作成功",      // 提示信息
  "data": {}             // 响应数据
}
```

### 错误码说明

| 错误码 | 说明 |
|--------|------|
| 200 | 操作成功 |
| 400 | 请求参数错误 |
| 401 | 未授权，请先登录 |
| 403 | 无权限访问 |
| 404 | 资源不存在 |
| 500 | 服务器错误 |
| 1001 | 用户不存在 |
| 1002 | 密码错误 |
| 1008 | 用户已被禁用 |
| 1009 | Token无效 |
| 1010 | Token已过期 |

---

## 在线API文档

系统集成了Knife4j在线API文档，启动后端服务后访问：

**文档地址**: `http://localhost:8080/doc.html`

在Knife4j文档中可以直接进行接口测试，无需使用Postman等工具。
