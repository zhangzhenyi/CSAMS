# 工地电子档案管理系统 - 部署文档

## 目录

1. [系统环境要求](#系统环境要求)
2. [数据库部署](#数据库部署)
3. [后端部署](#后端部署)
4. [前端部署](#前端部署)
5. [Nginx配置](#nginx配置)
6. [常见问题](#常见问题)

---

## 系统环境要求

### 基础环境

- **操作系统**: Windows/Linux/macOS
- **JDK**: JDK 17 或更高版本
- **Node.js**: Node.js 18 或更高版本
- **MySQL**: MySQL 8.0 或更高版本
- **Maven**: Maven 3.6 或更高版本

### 推荐配置

- **CPU**: 4核及以上
- **内存**: 8GB及以上
- **磁盘**: 50GB及以上可用空间

---

## 数据库部署

### 1. 安装MySQL

#### Windows

1. 下载MySQL安装包: https://dev.mysql.com/downloads/mysql/
2. 运行安装程序，按照提示完成安装
3. 记录root用户密码

#### Linux

```bash
# Ubuntu/Debian
sudo apt-get update
sudo apt-get install mysql-server

# CentOS/RHEL
sudo yum install mysql-server
```

### 2. 创建数据库

```sql
-- 登录MySQL
mysql -u root -p

-- 创建数据库
CREATE DATABASE csams DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 创建用户并授权
CREATE USER 'csams'@'localhost' IDENTIFIED BY 'Csams@2024';
GRANT ALL PRIVILEGES ON csams.* TO 'csams'@'localhost';
FLUSH PRIVILEGES;
```

### 3. 导入数据脚本

```bash
# 导入建表脚本
mysql -u csams -p csams < db/schema.sql

# 导入第二部分建表脚本
mysql -u csams -p csams < db/schema_part2.sql

# 导入初始化数据
mysql -u csams -p csams < db/data.sql
```

### 4. 验证数据库

```sql
-- 登录数据库
mysql -u csams -p csams

-- 查看表
SHOW TABLES;

-- 查看用户
SELECT * FROM sys_user;
```

---

## 后端部署

### 1. 修改配置文件

编辑 `back/src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/csams?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
    username: csams
    password: Csams@2024

file:
  upload:
    path: /data/csams/uploads
```

### 2. 编译打包

```bash
cd back

# Maven打包
mvn clean package -DskipTests

# 打包完成后，jar包位置
# back/target/csams-backend-1.0.0.jar
```

### 3. 运行应用

#### 方式1: 直接运行

```bash
cd back/target
java -jar csams-backend-1.0.0.jar
```

#### 方式2: 后台运行

```bash
nohup java -jar csams-backend-1.0.0.jar > app.log 2>&1 &
```

#### 方式3: 指定JVM参数

```bash
java -Xms512m -Xmx1024m -jar csams-backend-1.0.0.jar
```

### 4. 验证后端服务

```bash
# 检查端口是否监听
netstat -ano | findstr "8080"  # Windows
netstat -tuln | grep 8080      # Linux

# 测试接口
curl http://localhost:8080/doc.html
```

### 5. 使用Systemd管理(Linux)

创建服务文件 `/etc/systemd/system/csams-backend.service`:

```ini
[Unit]
Description=CSAMS Backend Service
After=network.target

[Service]
Type=simple
User=csams
WorkingDirectory=/opt/csams
ExecStart=/usr/bin/java -jar /opt/csams/csams-backend-1.0.0.jar
Restart=on-failure
RestartSec=10

[Install]
WantedBy=multi-user.target
```

启动服务:

```bash
systemctl daemon-reload
systemctl start csams-backend
systemctl enable csams-backend
systemctl status csams-backend
```

---

## 前端部署

### 1. 安装依赖

```bash
cd front

# 使用npm
npm install

# 或使用yarn
yarn install

# 或使用pnpm
pnpm install
```

### 2. 修改配置

编辑 `.env.production`:

```env
NODE_ENV=production
VITE_API_BASE_URL=http://your-server-ip:8080
```

### 3. 编译打包

```bash
# 生产环境打包
npm run build

# 打包完成后，dist目录包含静态文件
# front/dist/
```

### 4. 部署静态文件

#### 方式1: Nginx部署

```bash
# 将dist目录复制到Nginx目录
cp -r front/dist/* /var/www/csams/

# 或软链接
ln -s /data/csams/dist /var/www/csams
```

#### 方式2: 静态文件服务器

```bash
# 使用Python简单HTTP服务器
cd front/dist
python3 -m http.server 3000

# 使用Node.js http-server
npm install -g http-server
http-server -p 3000
```

### 5. 验证前端服务

访问 `http://localhost:3000` 或配置的域名。

---

## Nginx配置

### 1. 安装Nginx

#### Linux

```bash
# Ubuntu/Debian
sudo apt-get install nginx

# CentOS/RHEL
sudo yum install nginx
```

#### Windows

下载: http://nginx.org/en/download.html

### 2. 配置反向代理

创建配置文件 `/etc/nginx/conf.d/csams.conf`:

```nginx
server {
    listen 80;
    server_name your-domain.com;

    # 前端静态文件
    location / {
        root /var/www/csams;
        index index.html;
        try_files $uri $uri/ /index.html;
    }

    # 后端API代理
    location /api/ {
        proxy_pass http://localhost:8080/api/;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
        
        # 文件上传大小限制
        client_max_body_size 100m;
    }

    # API文档
    location /doc.html {
        proxy_pass http://localhost:8080/doc.html;
    }

    # 静态文件访问
    location /uploads/ {
        alias /data/csams/uploads/;
        autoindex on;
    }
}
```

### 3. HTTPS配置(使用Let's Encrypt)

```bash
# 安装certbot
sudo apt-get install certbot python3-certbot-nginx

# 获取证书
sudo certbot --nginx -d your-domain.com

# 自动续期
sudo certbot renew --dry-run
```

### 4. 启动Nginx

```bash
# 测试配置
nginx -t

# 重启Nginx
sudo systemctl restart nginx

# 开机自启
sudo systemctl enable nginx
```

---

## 常见问题

### 1. 数据库连接失败

**问题**: `Communications link failure`

**解决方案**:
- 检查MySQL服务是否启动
- 检查用户名密码是否正确
- 检查防火墙设置
- 确认数据库URL配置正确

### 2. 文件上传失败

**问题**: 文件上传大小超过限制

**解决方案**:
```yaml
# application.yml
spring:
  servlet:
    multipart:
      max-file-size: 100MB
      max-request-size: 100MB

# nginx.conf
client_max_body_size 100m;
```

### 3. 前端访问后端跨域

**问题**: CORS错误

**解决方案**: 后端已配置CORS，确保`SecurityConfig`中允许前端域名。

### 4. 端口被占用

**问题**: `Port 8080 is already in use`

**解决方案**:
```bash
# Windows
netstat -ano | findstr "8080"
taskkill /PID <pid> /F

# Linux
lsof -i :8080
kill -9 <pid>
```

### 5. 内存不足

**问题**: `Java heap space`

**解决方案**:
```bash
# 增加JVM内存
java -Xms1g -Xmx2g -jar csams-backend-1.0.0.jar
```

---

## 监控与日志

### 后端日志

日志文件位置: `logs/csams.log`

查看日志:
```bash
# 实时查看
tail -f logs/csams.log

# 查看错误日志
grep ERROR logs/csams.log
```

### Nginx日志

```bash
# 访问日志
tail -f /var/log/nginx/access.log

# 错误日志
tail -f /var/log/nginx/error.log
```

---

## 备份与恢复

### 数据库备份

```bash
# 备份
mysqldump -u csams -p csams > csams_backup_$(date +%Y%m%d).sql

# 恢复
mysql -u csams -p csams < csams_backup_20240202.sql
```

### 文件备份

```bash
# 备份上传文件
tar -czf uploads_backup_$(date +%Y%m%d).tar.gz /data/csams/uploads/

# 恢复
tar -xzf uploads_backup_20240202.tar.gz -C /data/csams/
```

---

## 性能优化建议

1. **数据库优化**
   - 添加适当的索引
   - 定期清理无用数据
   - 配置查询缓存

2. **应用优化**
   - 使用连接池
   - 启用Gzip压缩
   - 配置静态资源缓存

3. **服务器优化**
   - 使用负载均衡
   - 配置CDN加速
   - 启用HTTP/2

---

## 联系方式

如有问题，请联系技术支持。

**项目地址**: `d:/projects/CSAMS`

**在线文档**: `http://your-server-ip:8080/doc.html`
