# SHFG-Framework

> 一个通用的企业管理基础框架，提供前后端分离的完整解决方案，包含用户管理、菜单管理、权限控制等核心功能模块。

## 📋 项目简介

SHFG-Framework 是一个基于 Spring Boot 3 和 Vue 3 的企业级基础框架，旨在为快速构建管理系统提供完整的基础功能。框架采用前后端分离架构，集成了完善的权限认证、菜单管理、用户管理等核心功能，可作为各类管理系统的开发基础。

### 核心定位

- **通用基础框架**：可复用的企业管理基础功能
- **安全优先**：完整的权限认证与数据加密方案
- **开箱即用**：提供基础模块和工具类，快速启动开发
- **标准化架构**：遵循 Spring Boot 最佳实践和模块化设计

## 🛠 技术栈

### 后端技术

- **核心框架**：Spring Boot 3.5.7
- **JDK版本**：OpenJDK 17
- **权限认证**：Sa-Token 1.34+
- **数据持久化**：MyBatis-Plus 3.5+
- **数据库**：MySQL 8.0+
- **API文档**：Swagger 3.0 (Knife4j)
- **工具库**：Lombok
- **密码加密**：BCrypt + 动态盐

### 前端技术

- **核心框架**：Vue 3
- **Node版本**：v25.0.0
- **构建工具**：Vite
- **状态管理**：Pinia
- **路由管理**：Vue Router 4
- **HTTP客户端**：Axios
- **UI组件库**：Element Plus

## ✨ 核心特性

### 🔐 安全认证
- **前后端分离认证**：基于Sa-Token的Token认证机制
- **密码安全存储**：动态盐+BCrypt加密，数据库不存储明文密码
- **安全密码传输**：前端加密+后端验证的完整方案
- **权限精细化控制**：支持菜单权限、按钮权限等多级权限控制

### 📦 模块化架构
- **dao模块**：统一的数据访问层，提供基础CRUD功能
- **service-api模块**：接口定义模块，实现模块间解耦
- **web模块**：控制器层，统一处理HTTP请求
- **user模块**：用户管理核心功能
- **common模块**：公共工具类和常量定义
- **api-service模块**：外部HTTP服务调用能力

### 🛡 企业级功能
- **用户管理**：完整的用户增删改查、状态管理
- **菜单管理**：动态菜单配置，支持多级菜单
- **权限管理**：基于角色的权限控制（RBAC）
- **统一响应**：标准化的API响应格式
- **异常处理**：全局异常捕获和统一错误响应
- **参数校验**：统一的请求参数验证机制

### 🔧 开发友好
- **代码生成**：提供代码生成器，快速生成CRUD代码
- **接口文档**：集成Swagger，自动生成API文档
- **日志记录**：完整的操作日志记录
- **开发规范**：遵循Java和Spring Boot最佳实践

## 🏗 架构设计

### 整体架构

```
┌─────────────────────────────────────────────────────────────┐
│                        前端层 (Vue 3)                         │
│                   Vue Router + Pinia + Axios                 │
└────────────────────────┬────────────────────────────────────┘
                         │ HTTP/HTTPS
                         │ JWT Token
┌────────────────────────▼────────────────────────────────────┐
│                      Web层 (Controller)                      │
│                 统一异常处理 + 参数校验                        │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│                    Service层 (Business)                      │
│              Service Interface + Implementation              │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│                     DAO层 (Data Access)                      │
│                  MyBatis-Plus + Mapper                        │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│                      数据库层 (MySQL)                         │
│                      MySQL 8.0+                              │
└─────────────────────────────────────────────────────────────┘
```

### 模块划分

```
SHFG-Framework
├── dao                     # 数据访问层
│   ├── entity             # 所有实体类（统一管理）
│   ├── mapper             # 所有Mapper接口（统一管理）
│   └── config             # 数据库配置
├── common                  # 公共模块
│   ├── exception          # 异常定义
│   ├── result             # 响应封装
│   ├── utils              # 工具类
│   └── constant           # 常量定义
├── user                    # 用户模块
│   ├── service            # 业务逻辑
│   └── dto                # 数据传输对象
├── web                     # Web层（统一对外）
│   ├── controller         # 所有Controller（统一管理）
│   ├── Application        # 主启动类
│   ├── config             # Web配置
│   └── interceptor        # 拦截器
├── service-api            # 服务接口
│   └── interfaces         # 接口定义
└── api-service            # 外部服务调用
    └── client             # HTTP客户端
```

**架构规范**：
- ✅ 所有Entity和Mapper统一在dao模块管理
- ✅ 所有Controller统一在web模块管理
- ✅ 主启动类在web模块
- ✅ Service实现在各自业务模块
- ✅ 详细规范请参考 [架构文档](./docs/ARCHITECTURE.md)

### 安全策略

1. **认证流程**：
   - 前端发送加密密码
   - 后端解密并验证
   - 生成Token返回前端
   - 后续请求携带Token

2. **权限控制**：
   - URL级别权限验证
   - 方法级别权限控制
   - 菜单动态加载
   - 按钮级别权限

3. **数据安全**：
   - 密码BCrypt加密存储
   - 数据库连接加密
   - SQL注入防护
   - XSS防护

## 🚀 快速开始

### 环境要求

- JDK 17+
- Maven 3.8+
- MySQL 8.0+
- Node.js v25.0.0
- Git

### 后端启动

1. **克隆项目**
```bash
git clone https://github.com/yourusername/SHFG-Framework.git
cd SHFG-Framework
```

2. **配置数据库**
```properties
# application.yml
spring:
  datasource:
    url: jdbc:mysql://192.168.0.234:3306/shfg_framework?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
    username: root
    password: 1234567
```

3. **执行数据库脚本**
```bash
# 导入SQL脚本到数据库
mysql -h 192.168.0.234 -u root -p1234567 < docs/sql/init.sql
```

4. **启动应用**
```bash
mvn spring-boot:run
# 或
mvn clean package
java -jar target/framework-0.0.1-SNAPSHOT.jar
```

5. **访问接口文档**
```
http://localhost:8080/doc.html
```

### 前端启动

1. **进入前端目录**
```bash
cd front
```

2. **安装依赖**
```bash
npm install
```

3. **启动开发服务器**
```bash
npm run dev
```

4. **访问应用**
```
http://localhost:5173
```

### 默认账户

- 用户名：admin
- 密码：admin123

## 📁 目录结构

```
SHFG-Framework/
├── docs/                   # 项目文档
│   ├── sql/               # 数据库脚本
│   └── api/               # API文档
├── common/                 # 公共模块
│   └── src/
├── dao/                    # 数据访问模块
│   └── src/
├── user/                   # 用户模块
│   └── src/
├── web/                    # Web模块
│   └── src/
├── service-api/            # 服务接口模块
│   └── src/
├── api-service/            # 外部服务模块
│   └── src/
├── front/                  # 前端项目
│   ├── src/
│   ├── public/
│   ├── package.json
│   └── vite.config.js
├── pom.xml                 # Maven配置
├── README.md              # 项目说明
└── DEV_PLAN.md            # 开发计划
```

## 💡 核心功能说明

### 用户管理

- 用户CRUD操作
- 用户状态管理（启用/禁用）
- 密码重置功能
- 用户角色分配

### 菜单管理

- 动态菜单配置
- 多级菜单支持
- 菜单权限绑定
- 菜单排序功能

### 权限管理

- 基于角色的权限控制（RBAC）
- 角色权限配置
- 用户角色分配
- 权限数据缓存

### 登录认证

- 用户名密码登录
- Token自动续期
- 单点登录支持
- 登出功能

## 📝 开发规范

### 代码规范

- 遵循阿里巴巴Java开发手册
- 使用Lombok简化代码
- 统一异常处理机制
- 统一的日志输出格式

### 接口规范

- 统一的响应格式：`Result<T>`
- RESTful风格API设计
- 标准HTTP状态码
- 完整的参数校验

### 数据库规范

- 表名使用下划线命名
- 每个表包含通用字段（id, create_time, update_time等）
- 合理使用索引
- 避免使用保留字

### Git规范

- 主分支：master
- 开发分支：develop
- 功能分支：feature/*
- 提交信息规范：feat/fix/docs/style/refactor/perf/test

## 🚢 部署说明

### 后端部署

1. **构建应用**
```bash
mvn clean package -DskipTests
```

2. **Docker部署**
```bash
docker build -t shfg-framework:latest .
docker run -d -p 8080:8080 shfg-framework:latest
```

3. **生产环境配置**
- 修改application-prod.yml
- 配置数据库连接
- 配置Redis（如使用）
- 配置日志输出路径

### 前端部署

1. **构建前端**
```bash
cd front
npm run build
```

2. **部署到Nginx**
```nginx
server {
    listen 80;
    server_name your-domain.com;
    root /var/www/shfg-framework/dist;
    index index.html;
    
    location / {
        try_files $uri $uri/ /index.html;
    }
    
    location /api {
        proxy_pass http://localhost:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
    }
}
```

## 📄 许可证

本项目采用 MIT 许可证，详情请查看 [LICENSE](LICENSE) 文件。

## 🤝 贡献指南

欢迎贡献代码！请遵循以下步骤：

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启 Pull Request

## 📞 联系方式

- 项目地址：https://github.com/yourusername/SHFG-Framework
- 问题反馈：https://github.com/yourusername/SHFG-Framework/issues

---

⭐ 如果这个项目对你有帮助，请给个Star支持一下！
