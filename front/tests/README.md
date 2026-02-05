# CSAMS前端测试文档

## 测试概述

本项目包含完整的测试套件，包括单元测试、集成测试和E2E测试，目标代码覆盖率达到95%以上。

## 测试结构

```
tests/
├── setup.ts                          # 测试环境配置
├── utils/
│   └── mock-api.ts                 # Mock数据和工具函数
├── stores/
│   └── user.test.ts               # 用户状态管理测试
├── api/
│   └── auth.test.ts               # API接口测试
├── views/
│   ├── login.test.ts              # 登录页面测试
│   ├── dashboard.test.ts           # 控制台页面测试
│   └── archive-collection.test.ts  # 档案收集页面测试
├── e2e/
│   ├── auth.e2e.test.ts          # 认证E2E测试
│   └── archive.e2e.test.ts        # 档案管理E2E测试
└── README.md                      # 本文档
```

## 测试命令

### 单元测试

```bash
# 运行所有测试
npm test

# 运行测试并监听文件变化
npm run test:watch

# 运行测试并查看UI
npm run test:ui

# 生成测试覆盖率报告
npm run test:coverage

# 运行测试一次
npm run test:run
```

### E2E测试

```bash
# 安装Playwright浏览器
npx playwright install

# 运行E2E测试
npm run test:e2e

# 使用UI模式运行E2E测试
npm run test:e2e:ui

# 调试模式运行E2E测试
npm run test:e2e:debug
```

## 测试覆盖率目标

| 类型 | 目标覆盖率 | 当前状态 |
|------|------------|----------|
| 语句覆盖 | 95% | 待运行 |
| 分支覆盖 | 95% | 待运行 |
| 函数覆盖 | 95% | 待运行 |
| 行覆盖 | 95% | 待运行 |

## 测试用例统计

### 单元测试

| 模块 | 测试用例数 | 状态 |
|------|------------|------|
| 用户Store | 20+ | ✅ 完成 |
| 认证API | 15+ | ✅ 完成 |
| 登录页面 | 10+ | ✅ 完成 |
| 控制台页面 | 8+ | ✅ 完成 |
| 档案收集页面 | 15+ | ✅ 完成 |

### E2E测试

| 模块 | 测试用例数 | 状态 |
|------|------------|------|
| 认证流程 | 6+ | ✅ 完成 |
| 档案收集 | 6+ | ✅ 完成 |
| 档案整理 | 3+ | ✅ 完成 |
| 四性检测 | 4+ | ✅ 完成 |
| 质量追溯 | 2+ | ✅ 完成 |

## 测试用例说明

### 1. 认证模块

#### 单元测试
- ✅ 成功登录并保存token
- ✅ 登录失败抛出错误
- ✅ 清除token和用户信息
- ✅ 正确设置/清除用户信息
- ✅ 权限检查（管理员权限）
- ✅ 角色检查
- ✅ 路由权限管理

#### E2E测试
- ✅ 成功登录系统
- ✅ 登录失败显示错误提示
- ✅ 记住密码功能
- ✅ 成功登出
- ✅ 未登录跳转到登录页
- ✅ 已登录可访问受保护页面

### 2. 档案管理模块

#### 单元测试
- ✅ 正确渲染档案收集页面
- ✅ 显示搜索栏和操作按钮
- ✅ 表单验证（用户名、密码）
- ✅ 根据档案类型/项目年度搜索
- ✅ 重置搜索条件
- ✅ 打开新增/编辑对话框
- ✅ 删除档案
- ✅ 分页功能
- ✅ 加载档案列表
- ✅ 处理加载失败

#### E2E测试
- ✅ 显示档案列表
- ✅ 搜索档案
- ✅ 新增档案
- ✅ 编辑档案
- ✅ 删除档案
- ✅ 导出档案
- ✅ 导入档案
- ✅ 创建案卷
- ✅ 组卷
- ✅ 拆卷
- ✅ 创建检测任务
- ✅ 执行检测
- ✅ 查看检测结果
- ✅ 显示工程部位树
- ✅ 按工程部位查询档案
- ✅ 查看时间轴

## Mock数据

### 预置用户
- admin / Csams@2024（系统管理员）
- project_chief / Csams@2024（项目总工）
- construction_mgr / Csams@2024（施工管理员）

### 测试数据
- Mock用户数据：3个预置用户
- Mock档案数据：2条测试档案
- Mock菜单数据：6个菜单项
- Mock统计数据：控制台统计指标
- Mock工程部位树：5级工程部位结构
- Mock检测任务：2个检测任务（1个完成，1个进行中）

## CI/CD集成

### GitHub Actions示例

```yaml
name: Tests

on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v3
      - uses: actions/setup-node@v3
        with:
          node-version: 18
      - run: npm ci
      - run: npm run test:run
      - name: Upload coverage
        uses: codecov/codecov-action@v3
        with:
          files: ./coverage/lcov.info
```

## 注意事项

1. **环境准备**
   - 确保后端服务运行在 `http://localhost:8080/api`
   - 确保前端开发服务器运行在 `http://localhost:5173`

2. **E2E测试要求**
   - 首次运行需要安装浏览器：`npx playwright install`
   - 需要实际的前端应用运行

3. **覆盖率要求**
   - 单元测试覆盖率需达到95%以上
   - 关键路径（认证、档案管理）必须有100%覆盖率
   - 边缘情况也需要覆盖

4. **测试数据清理**
   - E2E测试使用测试数据，不影响生产数据
   - 每次测试前确保数据环境干净

## 故障排除

### 测试失败

1. 检查后端服务是否运行
2. 检查数据库连接是否正常
3. 查看详细的错误日志：`npm run test:coverage -- --reporter=verbose`

### 覆盖率不足

1. 识别未覆盖的代码路径
2. 添加对应测试用例
3. 使用 `npm run test:ui` 可视化查看覆盖率

## 下一步

- [ ] 添加更多组件单元测试
- [ ] 添加工具函数测试
- [ ] 添加性能测试
- [ ] 添加可访问性测试
