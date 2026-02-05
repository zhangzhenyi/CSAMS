# 工地电子档案管理系统 - 后端

## 项目简介

工地电子档案管理系统后端,基于Spring Boot 3.x + MyBatis-Plus + MySQL构建,提供档案管理、权限管理、业务流程等功能的RESTful API接口。

## 技术栈

- **Spring Boot 3.2.0**: 核心框架
- **MyBatis-Plus 3.5.5**: ORM框架
- **MySQL 8.0**: 数据库
- **Knife4j 4.4.0**: API文档
- **Hutool 5.8.24**: 工具类库
- **JWT 0.11.5**: Token认证
- **Lombok**: 简化代码
- **Spring Security**: 安全认证

## 项目结构

```
back/
├── src/
│   ├── main/
│   │   ├── java/com/csams/
│   │   │   ├── CsamsApplication.java          # 主启动类
│   │   │   ├── common/                        # 公共模块
│   │   │   │   ├── Result.java               # 统一返回结果
│   │   │   │   ├── PageResult.java           # 分页结果
│   │   │   │   └── ErrorCode.java            # 错误码枚举
│   │   │   ├── config/                        # 配置类
│   │   │   │   ├── MybatisPlusConfig.java    # MyBatis-Plus配置
│   │   │   │   └── Knife4jConfig.java       # Knife4j配置
│   │   │   ├── controller/                    # 控制器层
│   │   │   ├── service/                       # 服务层
│   │   │   │   └── impl/                     # 服务实现层
│   │   │   ├── mapper/                       # 数据访问层
│   │   │   ├── entity/                       # 实体类
│   │   │   │   ├── BaseEntity.java          # 基础实体
│   │   │   │   ├── SysUser.java             # 用户实体
│   │   │   │   ├── SysRole.java             # 角色实体
│   │   │   │   └── ...
│   │   │   ├── dto/                          # 数据传输对象
│   │   │   ├── vo/                           # 视图对象
│   │   │   ├── utils/                        # 工具类
│   │   │   └── exception/                    # 异常处理
│   │   │       ├── BusinessException.java    # 业务异常
│   │   │       └── GlobalExceptionHandler.java # 全局异常处理
│   │   └── resources/                        # 资源文件
│   │       ├── application.yml               # 主配置文件
│   │       └── mapper/                       # MyBatis XML映射文件
│   └── test/                                  # 测试代码
└── pom.xml                                    # Maven配置文件
```

## 快速开始

### 1. 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 8.0+

### 2. 数据库配置

由于数据库尚未安装,系统当前使用模拟数据运行。待数据库安装后,按以下步骤配置:

1. 创建数据库:
```sql
CREATE DATABASE csams DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
```

2. 执行建表脚本:
```bash
mysql -u root -p csams < db/schema.sql
mysql -u root -p csams < db/schema_part2.sql
```

3. 执行初始化数据:
```bash
mysql -u root -p csams < db/data.sql
```

4. 修改配置文件 `application.yml` 中的数据库连接信息:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/csams?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: your_password
```

### 3. 启动项目

```bash
# 进入后端目录
cd back

# 使用Maven启动
mvn spring-boot:run

# 或打包后启动
mvn clean package
java -jar target/csams-backend-1.0.0.jar
```

### 4. 访问API文档

启动成功后,访问 Knife4j API文档:

```
http://localhost:8080/api/doc.html
```

### 5. 测试接口

使用Postman或Knife4j在线文档进行接口测试。

## 开发规范

### 1. 命名规范

- **类名**: 大驼峰命名 (`UserService`)
- **方法/变量**: 小驼峰命名 (`getUserList`)
- **常量**: 全大写下划线 (`MAX_FILE_SIZE`)
- **包名**: 全小写 (`com.csams.controller`)

### 2. 代码分层

- **Controller层**: 只负责路由和参数校验,不包含业务逻辑
- **Service层**: 业务逻辑和事务控制
- **Mapper层**: 数据访问,不包含业务逻辑

### 3. 注释规范

- 所有类、方法必须添加中文注释
- 复杂逻辑需添加行内注释
- 接口使用Swagger注解生成API文档

### 4. 异常处理

- 使用自定义异常 `BusinessException` 抛出业务异常
- 使用 `GlobalExceptionHandler` 全局处理异常
- 返回统一格式 `Result<T>`

## API接口规范

### 1. 统一返回格式

**成功响应:**
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {}
}
```

**失败响应:**
```json
{
  "code": 500,
  "msg": "操作失败",
  "data": null
}
```

**分页响应:**
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "total": 100,
    "current": 1,
    "size": 10,
    "pages": 10,
    "records": []
  }
}
```

### 2. RESTful规范

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /user/{id} | 查询单个 |
| GET | /user/page | 分页查询 |
| POST | /user | 新增 |
| PUT | /user | 更新 |
| DELETE | /user/{id} | 删除 |

## 常见问题

### 1. 数据库连接失败

检查 `application.yml` 中的数据库连接信息是否正确。

### 2. 端口被占用

修改 `application.yml` 中的 `server.port` 配置。

### 3. API文档无法访问

检查是否正确引入 `knife4j` 依赖,以及配置是否正确。

## 联系方式

如有问题,请联系开发团队。

---

**版本**: 1.0.0
**更新时间**: 2026-02-02
