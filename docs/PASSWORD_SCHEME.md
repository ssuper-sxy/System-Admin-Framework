# 密码安全方案文档

## 概述

本文档详细说明SHFG-Framework项目的密码安全方案，采用**固定盐+随机盐+MD5**的加密方式，确保密码传输和存储的安全性。

## 核心原则

1. **明文密码不传输**：前端从不明文传输密码
2. **固定盐+随机盐**：双重加密确保安全性
3. **动态随机盐**：每次登录使用不同的随机盐
4. **后端不存储明文**：数据库只存储加密后的密码

---

## 固定盐配置

**前后端约定的固定盐**：
```java
private static final String SALT = "FRAMEWORK_SERVER_2025";
```

---

## 一、用户注册/修改密码流程

### A. 前端处理

1. **用户输入明文密码**

2. **使用固定盐加密**
   ```java
   // 使用MD5算法对密码+固定盐进行摘要
   String encryptedPassword = DigestUtils.md5DigestAsHex((password + SALT).getBytes());
   ```

3. **将加密后的密码传给后端**

### B. 后端处理

1. **接收前端传入的加密密码**
   - 不做任何处理，直接存储到数据库

2. **存储到数据库**
   ```sql
   password = MD5(明文密码 + 固定盐)  -- 前端传入
   ```
   
**注意**：nonce不存储到数据库，而是使用缓存动态生成，详见登录流程说明。

---

## 二、用户登录流程

### A. 前端处理

#### 步骤1：获取随机盐

**接口**：`GET /api/auth/nonce?username={username}`

**请求示例**：
```
GET /api/auth/nonce?username=admin
```

**响应示例**：
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "nonce": "a1b2c3d4e5f6g7h8i9j0k1l2m3n4o5p6"
  }
}
```

**后端处理**：
- 根据用户名查询用户ID
- 生成32位随机盐
- 存入Caffeine缓存（Key: 用户ID，Value: Nonce，过期时间5分钟）
- 每次登录都会生成不同的随机盐

#### 步骤2：加密密码

**密码加密公式**：
```java
// 第1步：使用固定盐加密
String step1 = DigestUtils.md5DigestAsHex((明文密码 + SALT).getBytes());

// 第2步：使用随机盐再次加密
String finalPassword = DigestUtils.md5DigestAsHex((step1 + nonce).getBytes());
```

**完整加密流程**：
```java
String plainPassword = "用户输入的明文密码";
String fixedSalt = "FRAMEWORK_SERVER_2025";
String randomNonce = "从后端获取的随机盐";

// 第1次加密：MD5(明文密码 + 固定盐)
String step1 = DigestUtils.md5DigestAsHex((plainPassword + fixedSalt).getBytes());

// 第2次加密：MD5(第1次结果 + 随机盐)
String finalPassword = DigestUtils.md5DigestAsHex((step1 + randomNonce).getBytes());

// 将finalPassword传给后端
```

#### 步骤3：调用登录接口

**接口**：`POST /api/auth/login`

**请求体**：
```json
{
  "username": "admin",
  "password": "MD5(MD5(明文密码 + 固定盐) + 随机盐)",
  "nonce": "从前端获取nonce接口返回的随机盐"
}
```

### B. 后端处理

#### 步骤1：接收登录请求

#### 步骤2：查询用户并验证nonce
```java
// 根据用户名查询用户
User user = userMapper.selectByUsername(request.getUsername());

// 从缓存中获取nonce（使用用户ID作为key）
String cachedNonce = nonceCache.getIfPresent(String.valueOf(user.getId()));

// 验证nonce是否存在且匹配
if (cachedNonce == null || !cachedNonce.equals(request.getNonce())) {
    throw new ServiceException("随机盐验证失败");
}
```

#### 步骤3：验证密码
```sql
-- 用户信息在步骤2已查询
SELECT password FROM sys_user WHERE username = ?
```

**验证公式**：
```java
// 前端传入：MD5(MD5(明文密码 + 固定盐) + 随机盐)
String frontendPassword = request.getPassword();

// 数据库存储：MD5(明文密码 + 固定盐)
String databasePassword = user.getPassword();

// 前端传入的随机盐
String nonce = request.getNonce();

// 后端计算：MD5(数据库密码 + 随机盐)
String backendPassword = MD5(databasePassword + nonce);

// 比较前端和后端的计算结果
if (frontendPassword.equals(backendPassword)) {
    // 登录成功
}
```

#### 步骤4：登录成功处理
```java
// 使nonce失效（一次性使用，使用用户ID作为key）
nonceCache.invalidate(String.valueOf(user.getId()));

// 生成Token
StpUtil.login(user.getId());
String token = StpUtil.getTokenValue();
```

#### 步骤5：返回Token和用户信息

---

## 三、数据库表结构

### sys_user表

| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | BIGINT | 用户ID |
| username | VARCHAR(50) | 用户名 |
| **password** | VARCHAR(255) | 密码（MD5(明文密码 + 固定盐)） |
| ... | ... | 其他字段 |

**注意**：nonce不存储在数据库中，使用Caffeine缓存动态生成和验证。

---

## 四、工具类说明

### PasswordUtils

```java
public class PasswordUtils {
    
    /**
     * 加密密码（注册/修改密码时使用）
     * 前端传入：MD5(明文密码 + 固定盐)
     * 后端直接存储
     */
    public static String hashPassword(String frontendPassword);
    
    /**
     * 验证密码（登录时使用）
     */
    public static boolean verifyPassword(String frontendPassword, String databasePassword, String nonce);
    
    /**
     * MD5加密
     */
    public static String md5Hash(String input);
    
    /**
     * 生成随机盐（Nonce）
     */
    public static String generateNonce();
}
```

---

## 五、API接口列表

### 1. 获取随机盐

**接口**：`GET /api/auth/nonce`

**参数**：
- `username` (必填): 用户名

**响应**：
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "nonce": "随机盐字符串"
  }
}
```

### 2. 用户登录

**接口**：`POST /api/auth/login`

**请求体**：
```json
{
  "username": "admin",
  "password": "MD5(MD5(明文密码 + 固定盐) + 随机盐)",
  "nonce": "从前端获取nonce接口返回的随机盐"
}
```

**响应**：
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "token": "登录Token",
    "userInfo": {
      "id": 1,
      "username": "admin",
      "nickname": "管理员",
      ...
    }
  }
}
```

---

## 六、前端实现示例（JavaScript）

```javascript
// 1. 获取随机盐
async function getNonce(username) {
  const response = await fetch(`/api/auth/nonce?username=${username}`);
  const data = await response.json();
  return data.data.nonce;
}

// 2. MD5加密（需要使用crypto-js库）
function md5Hash(input) {
  return CryptoJS.MD5(input).toString();
}

// 3. 登录流程
async function login(username, plainPassword) {
  // 步骤1：获取随机盐
  const nonce = await getNonce(username);
  
  // 步骤2：加密密码
  const fixedSalt = "FRAMEWORK_SERVER_2025";
  const step1 = md5Hash(plainPassword + fixedSalt);
  const finalPassword = md5Hash(step1 + nonce);
  
  // 步骤3：调用登录接口
  const response = await fetch('/api/auth/login', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json'
    },
    body: JSON.stringify({
      username: username,
      password: finalPassword,
      nonce: nonce  // 传递nonce给后端验证
    })
  });
  
  const data = await response.json();
  return data;
}
```

---

## 七、安全特性

1. **双重加密**：固定盐+随机盐，即使固定盐泄露，也无法破解密码
2. **动态随机盐**：每次登录使用不同的随机盐，防止重放攻击
3. **密码不传输明文**：从用户输入到数据库存储，密码全程加密
4. **数据库不存储明文**：即使数据库泄露，也无法获取明文密码

---

## 八、注意事项

1. **固定盐保密**：固定盐是前后端约定的关键，不得泄露
2. **Nonce一次性使用**：每个nonce只能使用一次，登录成功后立即失效
3. **Nonce自动过期**：nonce从生成到自动失效时间为5分钟
4. **Nonce缓存**：使用Caffeine缓存存储nonce，不占用数据库资源
5. **密码强度**：前端应提示用户使用强密码
6. **HTTPS传输**：生产环境必须使用HTTPS确保传输安全

---

**文档版本**：v1.0  
**最后更新**：2024-01-01  
**维护人员**：SHFG Team
