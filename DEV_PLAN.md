# SHFG-Framework 开发计划

## 📅 版本规划说明

本项目采用分版本迭代开发策略，共规划3个主要版本：

- **版本 1.0（MVP基础框架）**：最小可行版本，实现核心基础功能和安全认证
- **版本 2.0（功能完善）**：完善菜单权限管理，实现前后端完整对接
- **版本 3.0（生产就绪）**：性能优化、监控完善、文档齐全

每个版本由多个任务（TASK）组成，每个任务有明确的验收标准和开发提示词。

---

## 🎯 版本 1.0：MVP基础框架

目标：搭建基础框架架构，实现用户登录认证核心功能

### TASK001：项目基础配置与模块划分

**任务名称**：项目基础配置与模块划分  
**版本**：1.0  
**状态**：计划中  
**依赖**：无

#### 功能描述
搭建项目基础架构，完成Maven多模块配置、依赖管理，创建标准化的项目目录结构。

#### 验收标准清单
- [ ] Maven多模块项目结构创建完成
- [ ] 父POM配置包含各模块依赖版本管理
- [ ] common模块创建并配置Lombok、验证框架
- [ ] dao模块创建并配置MyBatis-Plus
- [ ] user模块创建并配置Spring Boot
- [ ] web模块创建并配置Swagger
- [ ] 各模块间依赖关系配置正确
- [ ] 项目可以成功编译打包

#### 注意事项
- 使用Spring Boot 3.5.7，确保兼容性
- 统一使用JDK 17特性
- 各模块间避免循环依赖
- 统一编码格式（UTF-8）

#### 子任务清单

**子任务1：更新父POM配置**
- 添加Spring Boot、MyBatis-Plus、Sa-Token、Swagger等依赖
- 配置模块版本号管理
- 配置Maven编译器插件

**子任务2：创建common模块**
- 创建common模块目录结构
- 配置POM依赖（Lombok、Hutool等）
- 实现BaseEntity、Result、PageResult等基础类

**子任务3：创建dao模块**
- 创建dao模块目录结构
- 配置MyBatis-Plus依赖
- 创建BaseMapper接口
- 配置数据库连接

**子任务4：创建user模块**
- 创建user模块目录结构
- 配置Spring Boot依赖
- 配置Sa-Token
- 创建基础Controller

**子任务5：创建web模块**
- 创建web模块目录结构
- 配置Swagger依赖
- 配置全局异常处理
- 配置CORS跨域

**子任务6：集成测试**
- 编译整个项目
- 验证模块依赖关系
- 启动应用检查是否有错误

#### 完整AI提示词

```markdown
现在需要为SHFG-Framework项目创建多模块Maven项目结构。请按照以下要求执行：

1. 修改根目录pom.xml，添加以下模块：common、dao、user、web
2. 在properties中添加版本号管理：
   - spring-boot: 3.5.7
   - mybatis-plus: 3.5.5
   - sa-token: 1.37.0
   - knife4j: 4.4.0
   - mysql: 8.0.33
   - hutool: 5.8.22

3. 在dependencies中添加所有模块共用的依赖（不带版本号）

4. 创建6个子模块目录：
   - framework-common/（公共模块）
   - framework-dao/（数据访问模块）
   - framework-user/（用户模块）
   - framework-web/（Web模块）
   - framework-service-api/（服务接口模块）
   - framework-api-service/（外部服务模块）

5. 为每个模块创建对应的pom.xml文件

6. 在common模块中创建基础类：
   - BaseEntity（包含id、createTime、updateTime等字段）
   - Result<T>统一返回类
   - PageResult<T>分页返回类
   - ServiceException自定义异常

7. 在dao模块中配置MyBatis-Plus：
   - 创建MyBatisPlusConfig配置类
   - 配置分页插件
   - 配置数据库连接

8. 在user模块中创建基础结构：
   - User实体类
   - UserMapper接口
   - UserService接口和实现
   - UserController控制器

9. 在web模块中配置Swagger和全局异常处理

完成后确保项目可以正常编译启动。
```

---

### TASK002：common模块公共类实现

**任务名称**：common模块公共类实现  
**版本**：1.0  
**状态**：计划中  
**依赖**：TASK001

#### 功能描述
实现公共模块的所有工具类和基础类，为其他模块提供通用的功能支持。

#### 验收标准清单
- [ ] BaseEntity基类实现完成
- [ ] Result统一响应类实现
- [ ] PageRequest分页请求类实现
- [ ] ServiceException异常类实现
- [ ] 常量类Constant实现
- [ ] 工具类Utils包创建（加密工具、IP工具等）
- [ ] 所有类都有完整的注释和JavaDoc

#### 注意事项
- Result类支持泛型，包含success、fail、data等字段
- PageRequest包含pageNum、pageSize、total等字段
- 异常类继承RuntimeException
- 工具类方法都是static方法

#### 子任务清单

**子任务1：实现BaseEntity**
- 包含id（Long类型）
- 包含createTime、updateTime（LocalDateTime类型）
- 包含createBy、updateBy（String类型）
- 使用Lombok注解

**子任务2：实现Result统一响应**
- 包含code、message、data、timestamp字段
- 提供静态方法success()、fail()
- 支持泛型Result<T>

**子任务3：实现PageRequest分页请求**
- 包含pageNum、pageSize字段
- 提供默认值（pageNum=1, pageSize=10）
- 包含校验注解

**子任务4：实现ServiceException异常**
- 继承RuntimeException
- 包含错误码和错误消息
- 支持错误码枚举

**子任务5：创建工具类**
- PasswordUtils：密码加密校验工具
- IpUtils：IP地址解析工具
- EncryptUtils：加密解密工具
- DateUtils：日期格式化工具

**子任务6：创建Constant常量类**
- 用户状态常量
- 删除状态常量
- 系统配置常量

#### 完整AI提示词

```markdown
现在需要实现common模块的公共类。请按照以下要求执行：

1. 在common模块的com.shfg.kauu.framework.common.entity包下创建：
   - BaseEntity.java：包含id、createTime、updateTime、createBy、updateBy字段

2. 在common模块的com.shfg.kauu.framework.common.result包下创建：
   - Result.java：统一响应类
     - 字段：code(Integer)、message(String)、data(T)、timestamp(LocalDateTime)
     - 方法：success(data)、success(message, data)、fail(message)、fail(code, message)
   
   - PageResult.java：分页响应类
     - 继承Result<List<T>>
     - 字段：total(Long)、pageNum(Integer)、pageSize(Integer)、pages(Integer)

3. 在common模块的com.shfg.kauu.framework.common.request包下创建：
   - PageRequest.java：分页请求类
     - 字段：pageNum、pageSize
     - 默认值：pageNum=1, pageSize=10
     - 添加@Min、@Max校验注解

4. 在common模块的com.shfg.kauu.framework.common.exception包下创建：
   - ServiceException.java：业务异常类
     - 继承RuntimeException
     - 字段：code(Integer)、message(String)
     - 构造函数：ServiceException(message)、ServiceException(code, message)

5. 在common模块的com.shfg.kauu.framework.common.constant包下创建：
   - CommonConstant.java：通用常量
     - DELETED_YES = 1（已删除）
     - DELETED_NO = 0（未删除）
     - USER_STATUS_ENABLE = 1（启用）
     - USER_STATUS_DISABLE = 0（禁用）

6. 在common模块的com.shfg.kauu.framework.common.utils包下创建：
   - PasswordUtils.java：密码工具类
     - hashPassword(password): String - 使用BCrypt加密密码
     - verifyPassword(plainPassword, hashedPassword): boolean - 验证密码
   
   - IpUtils.java：IP工具类
     - getRealIp(request): String - 获取真实IP地址
   
   - EncryptUtils.java：加密工具类
     - encryptAES(data, key): String - AES加密
     - decryptAES(data, key): String - AES解密
   
   - DateUtils.java：日期工具类
     - format(DateTime, pattern): String - 格式化日期
     - parse(dateStr, pattern): LocalDateTime - 解析日期

所有类使用Lombok注解简化代码，添加完整的JavaDoc注释。
```

---

### TASK003：dao模块数据访问层实现

**任务名称**：dao模块数据访问层实现  
**版本**：1.0  
**状态**：计划中  
**依赖**：TASK002

#### 功能描述
配置MyBatis-Plus，实现数据访问层基础功能，包括BaseMapper、分页插件等。

#### 验收标准清单
- [ ] MyBatis-Plus配置类完成
- [ ] 分页插件配置完成
- [ ] BaseMapper接口创建完成
- [ ] 数据库连接配置完成
- [ ] 可以正常执行CRUD操作
- [ ] 分页查询功能正常

#### 注意事项
- 使用HikariCP连接池
- 配置MyBatis-Plus的代码生成器
- 配置逻辑删除功能
- 配置自动填充创建时间、更新时间

#### 子任务清单

**子任务1：配置MyBatis-Plus**
- 创建MyBatisPlusConfig配置类
- 配置分页插件PaginationInnerInterceptor
- 配置逻辑删除插件LogicDeleteInnerInterceptor
- 配置元数据处理器MetaObjectHandler

**子任务2：配置数据库连接**
- 在application.yml中配置数据源
- 配置HikariCP连接池参数
- 配置MyBatis相关参数

**子任务3：创建BaseMapper**
- 创建BaseMapper<T>接口
- 继承MyBatis-Plus的BaseMapper
- 添加自定义通用方法

**子任务4：实现自动填充**
- 创建MyMetaObjectHandler类
- 实现insertFill和updateFill方法
- 自动填充createTime、updateTime等字段

**子任务5：配置Mapper扫描**
- 在主启动类添加@MapperScan注解
- 配置扫描路径

#### 完整AI提示词

```markdown
现在需要实现dao模块的数据访问层。请按照以下要求执行：

1. 在dao模块的com.shfg.kauu.framework.dao.config包下创建：
   - MyBatisPlusConfig.java：MyBatis-Plus配置类
     - 配置分页插件：new PaginationInnerInterceptor()
     - 配置逻辑删除插件：new LogicDeleteInnerInterceptor()
     - 设置数据库类型：DbType.MYSQL
   
   - MyMetaObjectHandler.java：自动填充处理器
     - 实现MetaObjectHandler接口
     - insertFill方法：自动填充createTime、createBy
     - updateFill方法：自动填充updateTime、updateBy

2. 在dao模块的com.shfg.kauu.framework.dao.mapper包下创建：
   - BaseMapper.java：基础Mapper接口
     - 继承MyBatis-Plus的com.baomidou.mybatisplus.core.mapper.BaseMapper<T>
     - 添加自定义方法（如selectById、insert等）

3. 在src/main/resources/application.yml中添加数据库配置：
   spring:
     datasource:
       driver-class-name: com.mysql.cj.jdbc.Driver
       url: jdbc:mysql://localhost:3306/shfg_framework?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
       username: root
       password: root
       hikari:
         minimum-idle: 5
         maximum-pool-size: 20
         idle-timeout: 300000
   
   mybatis-plus:
     mapper-locations: classpath:mapper/*.xml
     type-aliases-package: com.shfg.kauu.framework.dao.entity
     configuration:
       map-underscore-to-camel-case: true
       log-impl: org.apache.ibatis.logging.stdout.StdOutImpl
     global-config:
       db-config:
         logic-delete-field: deleted
         logic-delete-value: 1
         logic-not-delete-value: 0
         id-type: ASSIGN_ID

4. 在主启动类ShfgFrameworkApplication上添加注解：
   - @MapperScan("com.shfg.kauu.framework.dao.mapper")

完成后确保可以正常连接数据库。
```

---

### TASK004：user模块用户管理实现

**任务名称**：user模块用户管理实现  
**版本**：1.0  
**状态**：计划中  
**依赖**：TASK003

#### 功能描述
实现用户管理核心功能，包括用户实体、Mapper、Service、Controller，支持用户的增删改查。

#### 验收标准清单
- [ ] User实体类创建完成
- [ ] UserMapper接口创建完成
- [ ] UserService接口和实现创建完成
- [ ] UserController创建完成
- [ ] 用户CRUD功能测试通过
- [ ] 用户分页查询功能正常
- [ ] Swagger接口文档可以正常访问

#### 注意事项
- 密码使用BCrypt加密存储
- 用户状态字段使用枚举
- 使用DTO进行数据传输
- 添加请求参数校验
- 使用事务保证数据一致性

#### 子任务清单

**子任务1：创建User实体类**
- 继承BaseEntity
- 包含username、password、nickname、email、phone、avatar、status等字段
- 使用Lombok注解
- 添加@TableName注解指定表名

**子任务2：创建UserMapper**
- 继承BaseMapper<User>
- 添加自定义查询方法
- 使用@Mapper注解

**子任务3：创建UserService**
- 定义save、updateById、removeById、getById、list、page等方法
- 实现密码加密逻辑
- 添加参数校验

**子任务4：创建UserDTO**
- 创建UserSaveDTO、UserUpdateDTO、UserQueryDTO
- 添加校验注解

**子任务5：创建UserController**
- 实现增删改查接口
- 添加@Api注解生成Swagger文档
- 使用Result封装返回结果
- 添加参数校验

**子任务6：测试验证**
- 测试用户新增
- 测试用户查询
- 测试用户更新
- 测试用户删除

#### 完整AI提示词

```markdown
现在需要实现user模块的用户管理功能。请按照以下要求执行：

1. 在user模块的com.shfg.kauu.framework.user.entity包下创建：
   - User.java：用户实体类
     - 字段：username、password、nickname、email、phone、avatar、status、deleted
     - 继承BaseEntity
     - 使用@TableName("sys_user")指定表名
     - 使用Lombok的@Data、@Builder、@NoArgsConstructor、@AllArgsConstructor注解

2. 创建数据库表SQL：
   CREATE TABLE sys_user (
       id BIGINT PRIMARY KEY AUTO_INCREMENT,
       username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
       password VARCHAR(255) NOT NULL COMMENT '密码',
       nickname VARCHAR(50) COMMENT '昵称',
       email VARCHAR(100) COMMENT '邮箱',
       phone VARCHAR(20) COMMENT '手机号',
       avatar VARCHAR(255) COMMENT '头像',
       status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
       deleted TINYINT DEFAULT 0 COMMENT '是否删除：0-否，1-是',
       create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
       update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
       create_by VARCHAR(50),
       update_by VARCHAR(50)
   ) COMMENT='用户表';

3. 在user模块的com.shfg.kauu.framework.user.mapper包下创建：
   - UserMapper.java：用户Mapper接口
     - 继承BaseMapper<User>
     - 使用@Mapper注解

4. 在user模块的com.shfg.kauu.framework.user.dto包下创建：
   - UserSaveDTO.java：用户新增DTO
     - 字段：username、password、nickname、email、phone、avatar
     - 添加@NotBlank、@Email等校验注解
   
   - UserUpdateDTO.java：用户更新DTO
     - 字段：id、nickname、email、phone、avatar、status
   
   - UserQueryDTO.java：用户查询DTO
     - 字段：username、status、pageNum、pageSize

5. 在user模块的com.shfg.kauu.framework.user.service包下创建：
   - UserService.java：用户服务接口
     - 方法：save(UserSaveDTO)、update(UserUpdateDTO)、removeById(Long id)
     - 方法：getById(Long id)、list(UserQueryDTO)、page(UserQueryDTO)
   
   - UserServiceImpl.java：用户服务实现
     - 实现密码加密：使用PasswordUtils.hashPassword()
     - 实现参数校验
     - 实现分页查询
     - 添加@Transactional注解

6. 在user模块的com.shfg.kauu.framework.user.controller包下创建：
   - UserController.java：用户控制器
     - 实现POST /api/user - 新增用户
     - 实现PUT /api/user/{id} - 更新用户
     - 实现DELETE /api/user/{id} - 删除用户
     - 实现GET /api/user/{id} - 查询用户详情
     - 实现GET /api/user/list - 查询用户列表
     - 实现GET /api/user/page - 分页查询用户
     - 使用@Api、@ApiOperation注解
     - 使用Result封装返回结果
     - 添加参数校验

完成后启动应用，访问http://localhost:8080/doc.html测试接口。
```

---

### TASK005：web模块接口层实现

**任务名称**：web模块接口层实现  
**版本**：1.0  
**状态**：已完成  
**依赖**：TASK004

#### 功能描述
配置Web模块的基础功能，包括全局异常处理、统一响应包装、参数校验、跨域配置、Swagger文档等。

#### 验收标准清单
- [ ] 全局异常处理器实现
- [ ] 统一响应包装器配置
- [ ] Swagger配置完成
- [ ] CORS跨域配置完成
- [ ] 请求日志拦截器实现
- [ ] 参数校验统一处理

#### 注意事项
- 使用@ControllerAdvice实现全局异常处理
- 配置Swagger 3.0（使用Knife4j）
- CORS配置允许所有请求源
- 请求日志记录请求参数和响应结果

#### 子任务清单

**子任务1：创建全局异常处理器**
- 处理ServiceException
- 处理MethodArgumentNotValidException
- 处理ConstraintViolationException
- 处理其他异常

**子任务2：配置Swagger**
- 创建SwaggerConfig配置类
- 配置Docket Bean
- 配置API信息
- 集成Knife4j

**子任务3：配置CORS跨域**
- 创建WebMvcConfig配置类
- 配置CORS映射
- 允许所有请求方法

**子任务4：创建请求拦截器**
- 实现HandlerInterceptor接口
- 记录请求日志
- 计算请求耗时

**子任务5：配置Jackson序列化**
- 配置LocalDateTime序列化格式
- 配置NULL值处理

#### 完整AI提示词

```markdown
现在需要实现web模块的基础配置。请按照以下要求执行：

1. 在web模块的com.shfg.kauu.framework.web.exception包下创建：
   - GlobalExceptionHandler.java：全局异常处理器
     - 使用@RestControllerAdvice注解
     - 处理ServiceException：返回Result.fail(exception.getMessage())
     - 处理MethodArgumentNotValidException：返回参数校验错误信息
     - 处理ConstraintViolationException：返回参数校验错误信息
     - 处理其他Exception：记录日志，返回"系统错误"

2. 在web模块的com.shfg.kauu.framework.web.config包下创建：
   - SwaggerConfig.java：Swagger配置类
     - 使用@Configuration注解
     - 创建Docket Bean，设置API文档信息
     - API标题："SHFG-Framework API"
     - API描述："SHFG框架接口文档"
     - API版本："1.0"
     - 配置扫描路径："com.shfg.kauu.framework"
   
   - CorsConfig.java：跨域配置类
     - 实现WebMvcConfigurer接口
     - addCorsMappings方法：
       - 允许所有路径（/**）
       - 允许所有来源（*）
       - 允许所有方法（GET、POST、PUT、DELETE等）
       - 允许所有请求头（*）
       - 允许携带凭证（true）
   
   - JacksonConfig.java：Jackson配置类
     - 配置JavaTimeModule模块
     - 配置LocalDateTime格式为"yyyy-MM-dd HH:mm:ss"
     - 配置序列化时忽略NULL值

3. 在web模块的com.shfg.kauu.framework.web.interceptor包下创建：
   - RequestLogInterceptor.java：请求日志拦截器
     - 实现HandlerInterceptor接口
     - preHandle方法：记录请求开始时间
     - afterCompletion方法：计算请求耗时，记录日志
     - 使用Slf4j日志
     - 在WebMvcConfig中注册拦截器

4. 在web模块的pom.xml中添加依赖：
   - springdoc-openapi-ui: 2.2.0
   - knife4j-openapi3-spring-boot-starter: 4.4.0

5. 在src/main/resources/application.yml中添加配置：
   springdoc:
     api-docs:
       path: /v3/api-docs
     swagger-ui:
       path: /swagger-ui.html
   knife4j:
     enable: true

6. 在主启动类上添加注解：
   - @EnableKnife4j

完成后启动应用，访问http://localhost:8080/doc.html查看API文档。
```

---

### TASK006：Sa-Token权限认证集成

**任务名称**：Sa-Token权限认证集成  
**版本**：1.0  
**状态**：已完成  
**依赖**：TASK005

#### 完成内容
- Sa-Token配置已完成
- 登录、登出、获取用户信息接口已实现
- Token验证拦截器已配置
- 密码安全方案已实现（固定盐+随机盐+MD5）
- Nonce缓存管理已完成（使用Caffeine）
- 完整的日志系统已添加

#### 功能描述
集成Sa-Token实现用户登录认证、Token管理、权限校验等功能。

#### 验收标准清单
- [ ] Sa-Token配置完成
- [ ] 登录接口实现
- [ ] Token验证拦截器配置
- [ ] 登出接口实现
- [ ] 获取当前用户接口实现
- [ ] 权限注解可以使用

#### 注意事项
- Token存储在Redis中（生产环境）
- Token有效期设置为2小时
- 配置Token前缀为"Bearer "
- 异常返回统一的Result格式

#### 子任务清单

**子任务1：配置Sa-Token**
- 添加Sa-Token依赖
- 创建SaTokenConfig配置类
- 配置Token名称、有效期等参数

**子任务2：实现登录接口**
- 验证用户名密码
- 生成Token
- 返回Token给前端

**子任务3：配置权限拦截器**
- 创建SaTokenInterceptor拦截器
- 配置需要登录的路径
- 配置不需要登录的路径（登录接口等）

**子任务4：实现登出接口**
- 清除Token
- 返回登出成功

**子任务5：实现获取当前用户接口**
- 获取当前登录用户ID
- 返回用户信息

#### 完整AI提示词

```markdown
现在需要集成Sa-Token实现登录认证。请按照以下要求执行：

1. 在父POM中添加Sa-Token依赖：
   <dependency>
       <groupId>cn.dev33</groupId>
       <artifactId>sa-token-spring-boot3-starter</artifactId>
       <version>1.37.0</version>
   </dependency>
   <dependency>
       <groupId>cn.dev33</groupId>
       <artifactId>sa-token-redis-jackson</artifactId>
       <version>1.37.0</version>
   </dependency>
   <dependency>
       <groupId>org.apache.commons</groupId>
       <artifactId>commons-pool2</artifactId>
   </dependency>

2. 在src/main/resources/application.yml中添加Sa-Token配置：
   sa-token:
     token-name: Authorization
     timeout: 7200
     activity-timeout: -1
     is-concurrent: true
     is-share: true
     token-style: uuid
     is-log: false
   
   spring:
     redis:
       host: localhost
       port: 6379
       password:
       database: 0

3. 在user模块的com.shfg.kauu.framework.user.dto包下创建：
   - LoginDTO.java：登录DTO
     - 字段：username（String）、password（String）
     - 添加@NotBlank校验注解
   
   - LoginVO.java：登录返回VO
     - 字段：token（String）、userInfo（Object）

4. 在user模块的com.shfg.kauu.framework.user.service包下修改UserService：
   - 添加login(LoginDTO dto)方法
   - 验证用户名密码
   - 使用StpUtil.login(userId)生成Token
   - 返回Token和用户信息

5. 在user模块的com.shfg.kauu.framework.user.controller包下创建：
   - AuthController.java：认证控制器
     - POST /api/auth/login：登录接口
       - 接收LoginDTO参数
       - 调用UserService.login方法
       - 返回Result<LoginVO>
     
     - POST /api/auth/logout：登出接口
       - 使用StpUtil.logout()清除Token
       - 返回Result.success()
     
     - GET /api/auth/user/info：获取当前用户接口
       - 使用StpUtil.getLoginId()获取当前用户ID
       - 调用UserService.getById获取用户信息
       - 返回Result<User>

6. 在dao模块的com.shfg.kauu.framework.dao.entity包下修改User类：
   - 在select方法中排除password字段

7. 在web模块的com.shfg.kauu.framework.web.config包下创建：
   - SaTokenConfig.java：Sa-Token配置类
     - 创建拦截器注册方法
     - 拦截所有请求，排除登录接口
     - 在拦截器中验证Token

8. 在登录接口中修改密码校验逻辑：
   - 使用PasswordUtils.verifyPassword验证密码

完成后启动应用，测试登录接口。
```

---

## 🎯 版本 2.0：功能完善

目标：完善菜单管理和权限控制功能，实现前后端完整对接

### TASK007：菜单管理功能实现

**任务名称**：菜单管理功能实现  
**版本**：2.0  
**状态**：已完成  
**依赖**：TASK006

#### 功能描述
实现完整的菜单管理功能，支持多级菜单、菜单权限绑定、菜单排序等功能。

#### 验收标准清单
- [ ] Menu实体类创建完成
- [ ] MenuMapper创建完成
- [ ] MenuService实现完成
- [ ] MenuController实现完成
- [ ] 菜单CRUD功能正常
- [ ] 多级菜单查询正常
- [ ] 菜单树形结构返回正常

#### 注意事项
- 菜单类型分为目录、菜单、按钮
- 支持树形结构展示
- 支持菜单排序
- 菜单图标使用Element Plus图标库

#### 子任务清单

**子任务1：创建Menu实体类**
- 包含name、path、component、icon、parentId、sort等字段
- 添加menuType字段（目录、菜单、按钮）
- 添加permission字段（权限标识）

**子任务2：创建MenuMapper**
- 继承BaseMapper<Menu>
- 添加findMenuTree方法
- 添加findMenuListByUserId方法

**子任务3：创建MenuService**
- 实现菜单CRUD
- 实现菜单树形结构构建
- 实现根据用户ID查询菜单

**子任务4：创建MenuController**
- 实现菜单增删改查接口
- 实现获取当前用户菜单接口

#### 完整AI提示词

```markdown
现在需要实现菜单管理功能。请按照以下要求执行：

1. 创建数据库表：
   CREATE TABLE sys_menu (
       id BIGINT PRIMARY KEY AUTO_INCREMENT,
       name VARCHAR(50) NOT NULL COMMENT '菜单名称',
       path VARCHAR(200) COMMENT '路由路径',
       component VARCHAR(200) COMMENT '组件路径',
       icon VARCHAR(50) COMMENT '图标',
       parent_id BIGINT DEFAULT 0 COMMENT '父菜单ID',
       menu_type TINYINT DEFAULT 1 COMMENT '菜单类型：1-目录，2-菜单，3-按钮',
       permission VARCHAR(100) COMMENT '权限标识',
       sort INT DEFAULT 0 COMMENT '排序',
       visible TINYINT DEFAULT 1 COMMENT '是否显示：0-隐藏，1-显示',
       status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
       deleted TINYINT DEFAULT 0,
       create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
       update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
       create_by VARCHAR(50),
       update_by VARCHAR(50)
   ) COMMENT='菜单表';

2. 在user模块创建Menu实体类、Mapper、Service、Controller（参考User模块）

3. 实现菜单树形结构构建方法：
   - buildMenuTree(List<Menu> menus)方法
   - 使用递归构建树形结构

4. 实现获取当前用户菜单接口：
   - GET /api/menu/user/menu
   - 根据当前登录用户ID查询菜单
   - 返回树形结构

完成后测试菜单CRUD和菜单树查询功能。
```

---

### TASK008：权限管理功能实现

**任务名称**：权限管理功能实现  
**版本**：2.0  
**状态**：计划中  
**依赖**：TASK007

#### 功能描述
实现基于角色的权限控制（RBAC），包括角色管理、权限分配、用户角色绑定等功能。

#### 验收标准清单
- [ ] Role实体类创建完成
- [ ] RoleMenu关联表创建完成
- [ ] UserRole关联表创建完成
- [ ] 角色CRUD功能实现
- [ ] 角色权限分配功能实现
- [ ] 用户角色分配功能实现
- [ ] Sa-Token权限验证功能正常

#### 注意事项
- 使用Sa-Token的权限注解
- 配置权限拦截器
- 动态加载用户权限
- 权限数据缓存

#### 子任务清单

**子任务1：创建角色表**
- Role实体类
- sys_role表
- sys_role_menu关联表
- sys_user_role关联表

**子任务2：实现角色管理**
- RoleService实现CRUD
- 角色权限分配
- 用户角色分配

**子任务3：配置权限拦截器**
- 重写Sa-Token权限检查逻辑
- 从数据库加载用户权限

**子任务4：添加权限注解**
- 在Controller上添加权限注解
- 测试权限验证

#### 完整AI提示词

```markdown
现在需要实现权限管理功能。请按照以下要求执行：

1. 创建数据库表：
   CREATE TABLE sys_role (
       id BIGINT PRIMARY KEY AUTO_INCREMENT,
       name VARCHAR(50) NOT NULL COMMENT '角色名称',
       code VARCHAR(50) NOT NULL COMMENT '角色编码',
       remark VARCHAR(255) COMMENT '备注',
       status TINYINT DEFAULT 1,
       deleted TINYINT DEFAULT 0,
       create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
       update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
       create_by VARCHAR(50),
       update_by VARCHAR(50)
   ) COMMENT='角色表';
   
   CREATE TABLE sys_role_menu (
       role_id BIGINT NOT NULL,
       menu_id BIGINT NOT NULL,
       PRIMARY KEY (role_id, menu_id)
   ) COMMENT='角色菜单关联表';
   
   CREATE TABLE sys_user_role (
       user_id BIGINT NOT NULL,
       role_id BIGINT NOT NULL,
       PRIMARY KEY (user_id, role_id)
   ) COMMENT='用户角色关联表';

2. 创建Role实体类、Mapper、Service、Controller

3. 在UserService中添加绑定角色方法：
   - bindRole(Long userId, List<Long> roleIds)

4. 在RoleService中添加分配权限方法：
   - assignMenu(Long roleId, List<Long> menuIds)

5. 实现权限检查：
   - 创建StpInterface接口实现类
   - 实现getPermissionList方法
   - 从数据库查询用户权限

完成后测试权限分配和权限验证功能。
```

---

### TASK009：前端项目搭建与对接

**任务名称**：前端项目搭建与对接  
**版本**：2.0  
**状态**：计划中  
**依赖**：TASK008

#### 功能描述
创建Vue 3前端项目，实现登录、菜单、用户管理等页面，完成前后端对接。

#### 验收标准清单
- [ ] Vue 3项目创建完成
- [ ] 依赖安装完成
- [ ] 路由配置完成
- [ ] 状态管理配置完成
- [ ] API请求封装完成
- [ ] 登录页面实现
- [ ] 主布局实现
- [ ] 用户管理页面实现
- [ ] 菜单管理页面实现
- [ ] Token自动携带功能实现

#### 注意事项
- 使用Vue 3 Composition API
- 使用Pinia进行状态管理
- 使用Element Plus UI组件
- 配置Axios拦截器
- Token存储在localStorage中

#### 子任务清单

**子任务1：创建Vue项目**
- 使用Vite创建Vue 3项目
- 安装依赖：vue-router、pinia、axios、element-plus

**子任务2：配置路由**
- 配置基础路由
- 配置路由守卫
- Token验证

**子任务3：配置状态管理**
- 创建user store
- 创建app store

**子任务4：封装API请求**
- 配置Axios实例
- 配置请求拦截器
- 配置响应拦截器

**子任务5：实现登录页面**
- 创建登录表单
- 调用登录接口
- 存储Token
- 跳转到主页

**子任务6：实现主布局**
- 左侧菜单栏
- 顶部导航栏
- 主内容区
- 动态加载菜单

**子任务7：实现用户管理页面**
- 用户列表
- 添加用户
- 编辑用户
- 删除用户

**子任务8：实现菜单管理页面**
- 菜单列表（树形）
- 添加菜单
- 编辑菜单
- 删除菜单

#### 完整AI提示词

```markdown
现在需要创建Vue 3前端项目。请按照以下要求执行：

1. 创建front目录，使用Vite创建Vue 3项目：
   npm create vite@latest front -- --template vue

2. 进入front目录，安装依赖：
   cd front
   npm install vue-router@4 pinia axios element-plus
   npm install -D @vitejs/plugin-vue

3. 创建src/router/index.js：
   - 配置路由
   - 添加路由守卫
   - Token验证

4. 创建src/store/user.js：
   - 定义user state（token、userInfo）
   - 定义actions（login、logout、getUserInfo）

5. 创建src/utils/request.js：
   - 配置Axios实例
   - baseURL设置为http://localhost:8080
   - 请求拦截器添加Token
   - 响应拦截器处理错误

6. 创建src/api/user.js、menu.js等API文件

7. 创建登录页面src/views/Login.vue

8. 创建主布局src/layout/MainLayout.vue

9. 创建用户管理页面src/views/user/UserManage.vue

10. 创建菜单管理页面src/views/menu/MenuManage.vue

完成后启动前端项目，测试前后端对接。
```

---

## 🎯 版本 3.0：生产就绪

目标：性能优化、监控完善、文档齐全，达到生产环境标准

### TASK010：监控与性能优化

**任务名称**：监控与性能优化  
**版本**：3.0  
**状态**：计划中  
**依赖**：TASK009

#### 功能描述
添加应用监控、性能优化、日志管理等生产环境必需的功能。

#### 验收标准清单
- [ ] Spring Boot Actuator集成完成
- [ ] 应用健康检查正常
- [ ] 日志配置完成
- [ ] 数据库性能优化
- [ ] Redis缓存集成完成
- [ ] API接口性能测试通过

#### 注意事项
- 配置日志文件输出
- 使用Redis缓存热点数据
- 优化SQL查询
- 添加慢查询日志

#### 完整AI提示词

```markdown
现在需要进行监控和性能优化。请按照以下要求执行：

1. 添加Spring Boot Actuator依赖

2. 配置actuator端点：
   - /actuator/health
   - /actuator/info
   - /actuator/metrics

3. 配置日志输出到文件：
   - 使用logback-spring.xml
   - 按日期滚动日志
   - 区分不同日志级别

4. 集成Redis缓存：
   - 配置RedisTemplate
   - 缓存用户权限数据
   - 缓存菜单数据

5. 优化数据库查询：
   - 添加索引
   - 优化关联查询
   - 使用分页查询

6. 添加请求日志：
   - 记录请求参数
   - 记录响应结果
   - 记录执行时间

完成后测试各项功能是否正常。
```

---

### TASK011：文档与测试完善

**任务名称**：文档与测试完善  
**版本**：3.0  
**状态**：计划中  
**依赖**：TASK010

#### 功能描述
完善项目文档，编写单元测试，准备项目上线。

#### 验收标准清单
- [ ] README文档更新完成
- [ ] API文档完善
- [ ] 部署文档编写完成
- [ ] 单元测试覆盖率达到80%以上
- [ ] 集成测试编写完成
- [ ] 用户手册编写完成

#### 注意事项
- 文档要详细准确
- 测试用例要全面
- 部署文档要易于理解

#### 完整AI提示词

```markdown
现在需要完善文档和测试。请按照以下要求执行：

1. 更新README.md：
   - 添加项目截图
   - 完善快速开始指南
   - 添加常见问题

2. 编写API文档：
   - 完善Swagger文档
   - 添加接口说明

3. 编写部署文档：
   - 环境要求
   - 部署步骤
   - 配置文件说明

4. 编写单元测试：
   - Service层测试
   - Controller层测试

5. 编写用户手册：
   - 功能介绍
   - 操作指南

完成后准备项目上线。
```

---

## 📝 附录

### 开发规范

- 使用Git Flow工作流
- 提交信息遵循Conventional Commits规范
- 代码审查必须通过后才能合并
- 编写测试用例覆盖所有功能

### 常见问题

1. 如何处理冲突？
   - 优先使用开发分支合并，避免直接在master分支提交

2. 如何回滚版本？
   - 使用git revert回滚指定提交

3. 如何处理数据库迁移？
   - 使用Liquibase或Flyway管理数据库版本

---

**注意**：本文档会随着项目开发进度持续更新，请定期查看最新版本。
