# SHFG-Framework 架构规范

## 模块职责划分

### 1. common 模块
**职责**: 提供公共类、工具类和常量类  
**内容**:
- 公共实体基类（BaseEntity）
- 统一响应类（Result、PageResult）
- 请求基类（PageRequest）
- 异常类（ServiceException）
- 常量类（CommonConstant）
- 工具类（PasswordUtils、IpUtils、EncryptUtils等）

### 2. dao 模块
**职责**: 数据访问层，包含所有实体的定义和数据访问接口  
**内容**:
- **所有Entity实体类**（所有业务实体都定义在这里）
- **所有Mapper接口**（所有数据库操作接口都定义在这里）
- MyBatis-Plus配置（分页、逻辑删除等）
- 数据源配置

**规则**:
- ✅ 所有Entity必须在dao模块中定义
- ✅ 所有Mapper必须在dao模块中定义
- ✅ 其他模块通过依赖dao模块来使用Entity和Mapper

### 3. service-api 模块
**职责**: 定义Service接口  
**内容**:
- 业务逻辑接口定义
- DTO定义

### 4. user 模块（业务模块示例）
**职责**: 实现具体的业务逻辑  
**内容**:
- Service接口实现类
- 业务逻辑处理
- **不包含Entity和Mapper**（从dao模块引用）
- **不包含Controller**（Controller在web模块）

**规则**:
- ❌ 不定义Entity
- ❌ 不定义Mapper
- ❌ 不定义Controller
- ✅ 实现Service接口
- ✅ 依赖dao模块和service-api模块

### 5. api-service 模块
**职责**: 外部接口调用  
**内容**:
- HTTP客户端封装
- 第三方接口调用逻辑

### 6. web 模块
**职责**: Web层，统一对外提供接口  
**内容**:
- **所有Controller**（所有业务模块的Controller都定义在这里）
- **主启动类Application**（框架入口）
- 全局异常处理
- 拦截器配置
- Swagger配置
- 跨域配置

**规则**:
- ✅ 所有Controller必须在web模块中定义
- ✅ 主启动类必须在web模块中
- ✅ 统一异常处理
- ✅ 统一拦截器配置

## 模块依赖关系

```
web (依赖所有业务模块)
  ├── user
  ├── api-service
  └── ... (其他业务模块)

user (依赖 dao 和 service-api)
  ├── dao
  └── service-api

dao (依赖 common)

service-api (依赖 common)

common (无依赖)
```

## 代码组织示例

### Entity定义（在dao模块）
```
dao/src/main/java/com/shfg/framework/dao/entity/
  ├── User.java          # 用户实体
  ├── Role.java          # 角色实体
  └── Menu.java          # 菜单实体
```

### Mapper定义（在dao模块）
```
dao/src/main/java/com/shfg/framework/dao/mapper/
  ├── UserMapper.java    # 用户Mapper
  ├── RoleMapper.java    # 角色Mapper
  └── MenuMapper.java    # 菜单Mapper
```

### Controller定义（在web模块）
```
web/src/main/java/com/shfg/framework/web/controller/
  ├── UserController.java    # 用户Controller
  ├── RoleController.java    # 角色Controller
  └── MenuController.java    # 菜单Controller
```

### Service实现（在user等业务模块）
```
user/src/main/java/com/shfg/framework/user/service/impl/
  └── UserServiceImpl.java   # 用户Service实现
```

## 命名规范

- Entity: `{实体名}.java` (如: User.java)
- Mapper: `{实体名}Mapper.java` (如: UserMapper.java)
- Controller: `{实体名}Controller.java` (如: UserController.java)
- Service: `{实体名}Service.java` 和 `{实体名}ServiceImpl.java`
- DTO: `{实体名}{操作}DTO.java` (如: UserSaveDTO.java)

## 日志规范

### 日志框架
- 使用 **Lombok的@Slf4j注解** 简化日志定义
- 统一使用 `slf4j` 作为日志门面
- 日志实现使用 `logback`（Spring Boot默认）

### 日志级别
- **ERROR**: 系统错误、异常信息，需要立即处理
- **WARN**: 警告信息，可能的问题或异常情况
- **INFO**: 关键业务流程节点、重要操作记录
- **DEBUG**: 调试信息，详细的执行日志

### 关键节点日志规范
以下场景必须记录日志：

#### 1. 业务方法开始
```java
log.info("开始创建用户，用户名: {}", dto.getUsername());
```

#### 2. 业务方法成功
```java
log.info("用户创建成功，用户ID: {}, 用户名: {}", user.getId(), user.getUsername());
```

#### 3. 异常情况
```java
try {
    // 业务逻辑
    log.info("操作成功");
} catch (Exception e) {
    log.error("操作失败，参数: {}", param, e);
    throw e;
}
```

#### 4. 业务规则校验失败
```java
if (condition) {
    log.warn("校验失败，原因: {}, 参数: {}", reason, param);
    throw new ServiceException("错误信息");
}
```

### 日志内容要求
1. **包含关键参数**: 日志中应包含足够的上下文信息，便于问题排查
2. **避免敏感信息**: 不要记录密码、token等敏感信息
3. **异常堆栈**: 使用`log.error(message, exception)`记录完整异常堆栈
4. **结构化输出**: 使用占位符`{}`，避免字符串拼接
5. **简洁明了**: 日志内容应该简洁、准确、易于理解

### 典型场景示例

#### 用户创建
```java
@Slf4j
@Service
public class UserServiceImpl {
    
    public Long save(UserSaveDTO dto) {
        log.info("开始创建用户，用户名: {}", dto.getUsername());
        
        if (this.count(...) > 0) {
            log.warn("创建用户失败，用户名已存在: {}", dto.getUsername());
            throw new ServiceException("用户名已存在");
        }
        
        try {
            User user = User.builder()...build();
            this.save(user);
            log.info("用户创建成功，用户ID: {}, 用户名: {}", user.getId(), user.getUsername());
            return user.getId();
        } catch (Exception e) {
            log.error("创建用户失败，用户名: {}", dto.getUsername(), e);
            throw e;
        }
    }
}
```

#### 用户登录
```java
public LoginVO login(LoginDTO dto) {
    log.info("开始用户登录，用户名: {}", dto.getUsername());
    
    User user = this.getOne(...);
    if (user == null) {
        log.warn("登录失败，用户不存在，用户名: {}", dto.getUsername());
        throw new ServiceException("用户名或密码错误");
    }
    
    if (!passwordValid) {
        log.warn("登录失败，密码错误，用户名: {}, 用户ID: {}", dto.getUsername(), user.getId());
        throw new ServiceException("用户名或密码错误");
    }
    
    // 登录成功
    log.info("用户登录成功，用户名: {}, 用户ID: {}", dto.getUsername(), user.getId());
    return loginVO;
}
```

## 关键原则

1. **单一职责**: 每个模块只负责自己的职责
2. **统一管理**: Entity和Mapper统一在dao模块管理
3. **分层清晰**: Controller统一在web模块，Service在各业务模块
4. **依赖方向**: 上层依赖下层，避免循环依赖
5. **完善日志**: 关键节点和异常必须记录日志，便于问题排查和系统监控
