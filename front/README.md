# 工地电子档案管理系统 - 前端

## 项目简介

工地电子档案管理系统前端,基于Vue3 + TypeScript + Element Plus构建,提供档案管理、权限管理、业务流程等功能的Web界面。

## 技术栈

- **Vue 3.4.0**: 核心框架
- **TypeScript 5.3.3**: 类型安全
- **Vue Router 4.2.5**: 路由管理
- **Pinia 2.1.7**: 状态管理
- **Axios 1.6.5**: HTTP请求
- **Element Plus 2.5.0**: UI组件库
- **Vite 5.0.11**: 构建工具

## 项目结构

```
front/
├── public/                 # 静态资源
├── src/
│   ├── api/              # API接口
│   ├── assets/           # 静态资源
│   ├── components/       # 公共组件
│   ├── layouts/          # 布局组件
│   ├── router/           # 路由配置
│   ├── stores/           # 状态管理
│   ├── types/            # TypeScript类型定义
│   ├── utils/            # 工具函数
│   ├── views/            # 页面组件
│   ├── App.vue           # 根组件
│   └── main.ts           # 入口文件
├── index.html            # HTML模板
├── package.json          # 依赖配置
├── tsconfig.json         # TypeScript配置
└── vite.config.ts        # Vite配置
```

## 快速开始

### 1. 环境要求

- Node.js 18+
- npm 9+ 或 pnpm 8+

### 2. 安装依赖

```bash
npm install
# 或
pnpm install
```

### 3. 启动开发服务器

```bash
npm run dev
# 或
pnpm dev
```

访问地址: http://localhost:3000

### 4. 构建生产版本

```bash
npm run build
# 或
pnpm build
```

### 5. 预览生产版本

```bash
npm run preview
# 或
pnpm preview
```

## 开发规范

### 1. 命名规范

- **组件名**: 大驼峰命名 (`UserList.vue`)
- **文件名**: 小驼峰命名或短横线命名 (`userList.ts` 或 `user-list.ts`)
- **变量/函数**: 小驼峰命名 (`getUserList`)
- **常量**: 全大写下划线 (`MAX_FILE_SIZE`)
- **类/接口**: 大驼峰命名 (`UserInfo`, `IUserInfo`)

### 2. 代码风格

- 使用TypeScript进行类型约束
- 使用组合式API (Composition API)
- 使用 `<script setup>` 语法
- 组件使用单文件组件 (SFC)

### 3. 注释规范

- 组件、函数、复杂逻辑必须添加注释
- 注释使用中文

## 常见问题

### 1. 依赖安装失败

检查Node.js版本是否满足要求,尝试使用淘宝镜像:
```bash
npm config set registry https://registry.npmmirror.com
```

### 2. 端口被占用

修改 `vite.config.ts` 中的 `server.port` 配置。

### 3. 接口请求失败

检查后端服务是否启动,以及代理配置是否正确。

## 联系方式

如有问题,请联系开发团队。

---

**版本**: 1.0.0
**更新时间**: 2026-02-02
