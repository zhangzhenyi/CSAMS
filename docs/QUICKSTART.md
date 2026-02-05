# 工地电子档案管理系统 - 快速启动指南

## 前置要求

在开始之前，请确保已安装以下软件：

- **JDK 17+**: [下载地址](https://www.oracle.com/java/technologies/downloads/)
- **Node.js 18+**: [下载地址](https://nodejs.org/)
- **MySQL 8.0+**: [下载地址](https://dev.mysql.com/downloads/mysql/)
- **Maven 3.6+**: [下载地址](https://maven.apache.org/download.cgi)

---

## 快速启动(5分钟)

### 步骤1: 启动数据库

```bash
# 启动MySQL服务
# Windows: net start MySQL80
# Linux: sudo systemctl start mysql

# 登录MySQL
mysql -u root -p

# 执行以下SQL创建数据库和用户
CREATE DATABASE csams DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'csams'@'localhost' IDENTIFIED BY 'Csams@2024';
GRANT ALL PRIVILEGES ON csams.* TO 'csams'@'localhost';
FLUSH PRIVILEGES;
```

### 步骤2: 导入数据

```bash
# 进入项目目录
cd d:/projects/CSAMS

# 导入建表脚本
mysql -u csams -pCsams@2024 csams < db/schema.sql
mysql -u csams -pCsams@2024 csams < db/schema_part2.sql

# 导入初始化数据
mysql -u csams -pCsams@2024 csams < db/data.sql
```

### 步骤3: 启动后端

```bash
# 进入后端目录
cd back

# 修改数据库配置(如果需要)
# 编辑 src/main/resources/application.yml

# 编译并运行
mvn spring-boot:run
```

等待看到以下日志表示启动成功:
```
Started CsamsApplication in 5.234 seconds
```

### 步骤4: 启动前端

```bash
# 新开一个终端，进入前端目录
cd front

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

等待看到以下日志表示启动成功:
```
VITE v5.0.11  ready in 1234 ms

➜  Local:   http://localhost:5173/
➜  Network: use --host to expose
```

### 步骤5: 访问系统

打开浏览器访问: `http://localhost:5173`

**默认账号**: `admin`
**默认密码**: `Admin@123`

---

## 功能演示

### 1. 登录系统

使用默认账号登录系统。

### 2. 档案类型管理

进入 `系统管理 > 档案类型管理`，查看预置的10种档案类型:
- 质检档案
- 试验档案
- 施工管理档案
- 监理档案
- 设计档案
- ...

### 3. 档案收集

进入 `档案管理 > 档案收集`，创建新案卷:
1. 点击"新建案卷"
2. 填写案卷信息
3. 保存案卷

### 4. 档案整理

进入 `档案管理 > 档案整理`，体验档案整理流程:
1. 选择待整理的案卷
2. 调整文件顺序
3. 填写目录信息
4. 生成卷内目录

### 5. 四性检测

进入 `四性检测 > 执行检测`，对档案进行四性检测:
- 真实性检测
- 完整性检测
- 可用性检测
- 安全性检测

### 6. 质量追溯

进入 `质量追溯`:
- **工程部位**: 按工程部位树查看档案
- **时间轴**: 查看工程节点时间线

---

## 项目结构

```
d:\projects\CSAMS\
├── db/                    # 数据库脚本
│   ├── schema.sql        # 建表脚本
│   ├── schema_part2.sql  # 建表脚本(第二部分)
│   └── data.sql          # 初始化数据
├── back/                  # 后端项目(Spring Boot)
│   ├── src/main/java/com/csams/
│   │   ├── config/       # 配置类
│   │   ├── controller/   # 控制器
│   │   ├── service/      # 服务层
│   │   ├── mapper/       # 数据访问层
│   │   ├── entity/       # 实体类
│   │   └── ...
│   └── pom.xml
├── front/                 # 前端项目(Vue3 + TS)
│   ├── src/
│   │   ├── api/         # API接口
│   │   ├── components/   # 组件
│   │   ├── router/       # 路由
│   │   ├── stores/       # 状态管理
│   │   ├── views/       # 页面
│   │   └── ...
│   └── package.json
└── docs/                  # 文档
    ├── API_DOCUMENTATION.md
    ├── DEPLOYMENT.md
    └── QUICKSTART.md
```

---

## 常用命令

### 后端

```bash
cd back

# 编译
mvn clean package

# 运行
mvn spring-boot:run

# 跳过测试
mvn clean package -DskipTests

# 打包
mvn clean package -Pprod
```

### 前端

```bash
cd front

# 安装依赖
npm install

# 开发模式
npm run dev

# 生产构建
npm run build

# 预览构建
npm run preview
```

---

## 在线文档

- **API文档**: http://localhost:8080/doc.html
- **部署文档**: docs/DEPLOYMENT.md
- **接口文档**: docs/API_DOCUMENTATION.md

---

## 技术栈

### 后端
- Spring Boot 3.2.0
- MyBatis-Plus 3.5.5
- Spring Security + JWT
- Knife4j (API文档)
- MySQL 8.0+

### 前端
- Vue 3.4.0
- TypeScript 5.3.3
- Vite 5.0.11
- Element Plus 2.5.0
- Pinia 2.1.7
- Vue Router 4.2.5

---

## 常见问题

### 1. 端口被占用

**后端端口8080被占用**:
```bash
# Windows
netstat -ano | findstr "8080"
taskkill /PID <pid> /F

# Linux
lsof -i :8080
kill -9 <pid>
```

**前端端口5173被占用**:
```bash
# 修改 vite.config.ts 中的端口
server: {
  port: 3000  // 改为其他端口
}
```

### 2. 数据库连接失败

检查以下配置:
- MySQL服务是否启动
- 用户名密码是否正确
- 数据库URL是否正确
- 防火墙是否允许

### 3. 前端无法访问后端

检查:
- 后端是否正常启动
- 跨域配置是否正确
- API地址是否正确

---

## 下一步

完成快速启动后，您可以:

1. **阅读完整文档**
   - API文档: docs/API_DOCUMENTATION.md
   - 部署文档: docs/DEPLOYMENT.md

2. **开发新功能**
   - 参考现有代码结构
   - 遵循编码规范

3. **生产部署**
   - 参考部署文档
   - 配置Nginx反向代理

4. **定制开发**
   - 根据需求修改业务逻辑
   - 调整UI界面

---

## 技术支持

如有问题，请查看:
- 项目README: README1.md
- API文档: docs/API_DOCUMENTATION.md
- 部署文档: docs/DEPLOYMENT.md

---

**祝您使用愉快!** 🎉
