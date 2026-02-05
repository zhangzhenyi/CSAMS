# 前端测试开发指南

## 概述

本项目使用 **Jest** 作为测试框架，所有核心业务逻辑都需要有对应的单元测试。

## 当前测试状态

- **测试框架**: Jest + ts-jest
- **测试文件位置**: `tests/` 目录 和 `src/**/*.test.ts`
- **当前覆盖率**: **100%** (Statements, Branches, Functions, Lines)
- **测试命令**:
  ```bash
  npm run test:run      # 运行所有测试
  npm run test:coverage # 运行测试并生成覆盖率报告
  npm run test:watch    # 监听模式运行测试
  ```

## 测试文件命名规范

- 单元测试文件: `*.test.ts`
- 测试文件位置:
  - API 测试: `tests/api/*.test.ts`
  - Store 测试: `tests/stores/*.test.ts`
  - 工具函数测试: `src/utils/*.test.ts`
  - 类型定义测试: `tests/types/*.test.ts`

## 测试覆盖率要求

所有核心业务逻辑代码必须达到 **95%** 以上的覆盖率：

| 指标 | 要求 |
|------|------|
| Statements | ≥ 95% |
| Branches | ≥ 95% |
| Functions | ≥ 95% |
| Lines | ≥ 95% |

## 如何为新功能添加测试

### 1. API 模块测试模板

```typescript
import { xxxApi } from '@/api/xxx'

// Mock http module
const mockGet = jest.fn()
const mockPost = jest.fn()
const mockPut = jest.fn()
const mockDelete = jest.fn()

jest.mock('@/utils/request', () => ({
  http: {
    get: (...args: any[]) => mockGet(...args),
    post: (...args: any[]) => mockPost(...args),
    put: (...args: any[]) => mockPut(...args),
    delete: (...args: any[]) => mockDelete(...args)
  }
}))

describe('XXX API 测试', () => {
  beforeEach(() => {
    mockGet.mockClear()
    mockPost.mockClear()
    mockPut.mockClear()
    mockDelete.mockClear()
    jest.clearAllMocks()
  })

  it('应该成功执行操作', async () => {
    const mockResponse = {
      code: 200,
      msg: '操作成功',
      data: { id: 1, name: 'test' }
    }

    mockGet.mockResolvedValue(mockResponse)

    const response = await xxxApi.getById(1)

    expect(mockGet).toHaveBeenCalledWith('/api/xxx/1')
    expect(response.code).toBe(200)
    expect(response.data.id).toBe(1)
  })

  it('应该处理错误情况', async () => {
    const mockResponse = {
      code: 1001,
      msg: '参数错误',
      data: null
    }

    mockGet.mockResolvedValue(mockResponse)

    const response = await xxxApi.getById(999)

    expect(response.code).toBe(1001)
    expect(response.msg).toBe('参数错误')
  })
})
```

### 2. Store 模块测试模板

```typescript
import { setActivePinia, createPinia } from 'pinia'
import { useXxxStore } from '@/stores/xxx'
import * as xxxApiModule from '@/api/xxx'

jest.mock('@/api/xxx', () => ({
  xxxApi: {
    get: jest.fn(),
    add: jest.fn(),
    update: jest.fn(),
    delete: jest.fn()
  }
}))

describe('XXX Store', () => {
  let store: ReturnType<typeof useXxxStore>

  beforeEach(() => {
    setActivePinia(createPinia())
    store = useXxxStore()
    jest.clearAllMocks()
  })

  it('应该执行操作', async () => {
    const mockData = { id: 1, name: 'test' }
    jest.mocked(xxxApiModule.xxxApi.get).mockResolvedValue({ data: mockData })

    await store.loadData()

    expect(store.data).toEqual(mockData)
  })
})
```

### 3. 工具函数测试模板

```typescript
import { utilityFunction } from '@/utils/xxx'

describe('工具函数测试', () => {
  it('应该正确处理正常输入', () => {
    const result = utilityFunction('valid input')
    expect(result).toBe(true)
  })

  it('应该正确处理边界情况', () => {
    expect(utilityFunction('')).toBe(false)
    expect(utilityFunction(null)).toBe(false)
  })

  it('应该正确处理错误输入', () => {
    expect(() => utilityFunction(undefined)).toThrow()
  })
})
```

## 测试最佳实践

### 1. AAA 模式 (Arrange-Act-Assert)

```typescript
it('应该正确执行操作', async () => {
  // Arrange (准备)
  const mockResponse = { code: 200, data: { id: 1 } }
  mockGet.mockResolvedValue(mockResponse)

  // Act (执行)
  const result = await api.getById(1)

  // Assert (验证)
  expect(result.code).toBe(200)
  expect(result.data.id).toBe(1)
})
```

### 2. 测试命名规范

- 使用 `should` 开头描述期望的行为
- 描述清晰、具体
- 覆盖正常情况、边界情况和错误情况

```typescript
// ✅ 好的命名
it('应该在用户登录成功后保存 token', async () => { })
it('应该在用户不存在时返回 404 错误', async () => { })
it('应该在密码为空时拒绝登录', async () => { })

// ❌ 不好的命名
it('test login', async () => { })
it('works correctly', async () => { })
```

### 3. 每个测试独立

```typescript
beforeEach(() => {
  // 清除所有 mock
  jest.clearAllMocks()
  // 重置 localStorage
  localStorage.clear()
})
```

### 4. 测试数据工厂

```typescript
// 创建测试数据工厂函数
const createMockUser = (overrides = {}) => ({
  id: 1,
  username: 'testuser',
  realName: '测试用户',
  status: 1,
  ...overrides
})

// 使用
const user = createMockUser({ username: 'admin' })
```

## 提交代码前的检查清单

在提交代码前，请确保：

- [ ] 为新添加的函数/方法编写了单元测试
- [ ] 所有测试都能通过 (`npm run test:run`)
- [ ] 覆盖率仍然保持在 95% 以上 (`npm run test:coverage`)
- [ ] 测试覆盖了正常路径和异常路径
- [ ] 测试代码遵循本指南的规范

## CI/CD 集成

测试已集成到 CI/CD 流程中，提交代码时会自动运行：

```bash
# 本地验证
npm run test:coverage

# CI 中运行
npm run test:run -- --ci
```

## 常见问题

### Q: 如何处理 Vue 组件测试？

Vue 组件建议使用 E2E 测试（Playwright），单元测试主要针对业务逻辑。

### Q: 如何处理 Element Plus 组件？

在测试中 mock Element Plus 组件：

```typescript
jest.mock('element-plus', () => ({
  ElMessage: {
    success: jest.fn(),
    error: jest.fn(),
    warning: jest.fn()
  }
}))
```

### Q: 如何处理 localStorage？

测试中已经自动 mock 了 localStorage，可以直接使用：

```typescript
localStorage.setItem('token', 'test-token')
expect(localStorage.getItem('token')).toBe('test-token')
```

## 参考文档

- [Jest 官方文档](https://jestjs.io/docs/getting-started)
- [Vue Test Utils](https://test-utils.vuejs.org/)
- [Testing Library](https://testing-library.com/)

---

**记住：测试是代码质量的重要保障，每个新功能都需要有对应的测试！**
