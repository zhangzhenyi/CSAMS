# CSAMS前端快速测试指南

## 🚀 快速开始

### 1. 安装依赖

```bash
cd front
npm install
```

### 2. 安装E2E测试浏览器

```bash
npx playwright install
```

### 3. 运行测试

#### 方式1：一键运行所有测试（推荐）

**Windows:**
```cmd
run-all-tests.bat
```

**Linux/Mac:**
```bash
chmod +x run-all-tests.sh
./run-all-tests.sh
```

#### 方式2：分步运行

**步骤1：单元测试**
```bash
npm run test:run
```

**步骤2：覆盖率报告**
```bash
npm run test:coverage
```

**步骤3：E2E测试**
```bash
npm run test:e2e
```

## 📊 测试覆盖范围

### 核心功能（100%覆盖）
- ✅ 用户登录/登出
- ✅ 权限管理
- ✅ 档案收集
- ✅ 档案整理
- ✅ 四性检测
- ✅ 质量追溯

### 辅助功能（95%+覆盖）
- ✅ 数据统计
- ✅ 搜索过滤
- ✅ 分页功能
- ✅ 表单验证
- ✅ 错误处理

## 🎯 预期测试结果

### 单元测试
- 测试用例数：50+
- 预期通过率：100%
- 覆盖率目标：≥95%

### E2E测试
- 测试场景数：20+
- 预期通过率：100%
- 浏览器覆盖：3个

## 📝 测试账号

| 用户名 | 密码 | 角色 |
|--------|--------|------|
| admin | Csams@2024 | 系统管理员 |
| project_chief | Csams@2024 | 项目总工 |
| construction_mgr | Csams@2024 | 施工管理员 |

## 🔍 查看测试报告

### 单元测试报告
```bash
# 在浏览器中打开
start coverage/index.html

# 或
open coverage/index.html
```

### E2E测试报告
```bash
# 在浏览器中打开
start playwright-report/index.html

# 或
open playwright-report/index.html
```

## ⚡ 常用命令

```bash
# 监听模式运行测试
npm run test:watch

# UI模式查看测试
npm run test:ui

# 调试E2E测试
npm run test:e2e:debug

# 只运行特定测试文件
npm test -- login.test.ts

# 只运行特定测试用例
npm test -t "应该成功登录"
```

## 🐛 故障排除

### 问题：测试失败

**解决方案：**
1. 检查后端服务是否运行在 `http://localhost:8080/api`
2. 检查数据库连接是否正常
3. 清理缓存：`rm -rf node_modules && npm install`

### 问题：覆盖率不足

**解决方案：**
1. 打开 `coverage/index.html` 查看未覆盖的代码
2. 为红色标记的代码路径添加测试用例
3. 使用 `npm run test:ui` 交互式查看覆盖率

### 问题：E2E测试超时

**解决方案：**
1. 检查前端服务是否运行在 `http://localhost:5173`
2. 使用调试模式查看详细执行过程
3. 增加超时时间：在 `playwright.config.ts` 中修改配置

## 📚 详细文档

- [完整测试文档](./tests/README.md)
- [测试总结](./TEST_SUMMARY.md)

## ✨ 最佳实践

1. **开发前先写测试**：TDD开发模式
2. **每次提交运行测试**：确保不破坏现有功能
3. **关注覆盖率**：保持95%以上的覆盖率
4. **Mock外部依赖**：隔离测试单元
5. **使用有意义的断言**：清晰的测试消息

---

**准备好了吗？运行 `run-all-tests.bat` 开始测试！** 🚀
