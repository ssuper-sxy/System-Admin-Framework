package com.shfg.framework.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shfg.framework.common.constant.RoleConstant;
import com.shfg.framework.common.exception.ServiceException;
import com.shfg.framework.common.utils.PasswordUtils;
import com.shfg.framework.dao.entity.Role;
import com.shfg.framework.dao.entity.User;
import com.shfg.framework.dao.entity.UserRole;
import com.shfg.framework.dao.mapper.RoleMapper;
import com.shfg.framework.dao.mapper.UserMapper;
import com.shfg.framework.dao.mapper.UserRoleMapper;
import com.shfg.framework.user.dto.LoginDTO;
import com.shfg.framework.user.dto.LoginVO;
import com.shfg.framework.user.dto.UserQueryDTO;
import com.shfg.framework.user.dto.UserSaveDTO;
import com.shfg.framework.user.dto.UserUpdateDTO;
import com.shfg.framework.user.service.UserService;
import com.github.benmanes.caffeine.cache.Cache;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import java.util.HashMap;
import java.util.Map;

import java.util.List;

/**
 * 用户服务实现类
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private Cache<String, String> nonceCache;

    @Autowired
    private UserRoleMapper userRoleMapper;

    @Autowired
    private RoleMapper roleMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long save(UserSaveDTO dto) {
        log.info("开始创建用户，用户名: {}", dto.getUsername());
        
        // 检查用户名是否已存在
        if (this.count(new LambdaQueryWrapper<User>().eq(User::getUsername, dto.getUsername())) > 0) {
            log.warn("创建用户失败，用户名已存在: {}", dto.getUsername());
            throw new ServiceException("用户名已存在");
        }
        
        try {
            // 创建用户对象
            User user = User.builder()
                    .username(dto.getUsername())
                    .password(PasswordUtils.hashPassword(dto.getPassword())) // 前端已加密：MD5(明文密码 + 固定盐)
                    .nickname(dto.getNickname())
                    .email(dto.getEmail())
                    .phone(dto.getPhone())
                    .avatar(dto.getAvatar())
                    .status(1)
                    .build();
            
            // 保存用户
            this.save(user);
            
            // 自动分配默认角色（普通用户）
            try {
                Role defaultRole = roleMapper.selectOne(
                        new LambdaQueryWrapper<Role>().eq(Role::getCode, RoleConstant.USER));
                
                if (defaultRole != null) {
                    UserRole userRole = UserRole.builder()
                            .userId(user.getId())
                            .roleId(defaultRole.getId())
                            .build();
                    userRoleMapper.insert(userRole);
                    log.info("用户自动分配角色成功，用户ID: {}, 角色ID: {}", user.getId(), defaultRole.getId());
                } else {
                    log.warn("默认角色不存在，跳过角色分配，角色编码: {}", RoleConstant.USER);
                }
            } catch (Exception e) {
                log.error("用户自动分配角色失败，用户ID: {}", user.getId(), e);
                // 角色分配失败不影响用户创建
            }
            
            log.info("用户创建成功，用户ID: {}, 用户名: {}", user.getId(), user.getUsername());
            return user.getId();
        } catch (Exception e) {
            log.error("创建用户失败，用户名: {}", dto.getUsername(), e);
            throw e;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(UserUpdateDTO dto) {
        log.info("开始更新用户，用户ID: {}", dto.getId());
        
        // 查询用户
        User user = this.getById(dto.getId());
        if (user == null) {
            log.warn("更新用户失败，用户不存在，用户ID: {}", dto.getId());
            throw new ServiceException("用户不存在");
        }
        
        try {
            // 更新用户信息
            user.setNickname(dto.getNickname());
            user.setEmail(dto.getEmail());
            user.setPhone(dto.getPhone());
            user.setAvatar(dto.getAvatar());
            if (dto.getStatus() != null) {
                user.setStatus(dto.getStatus());
            }
            
            // 更新用户
            this.updateById(user);
            
            log.info("用户更新成功，用户ID: {}, 用户名: {}", user.getId(), user.getUsername());
        } catch (Exception e) {
            log.error("更新用户失败，用户ID: {}", dto.getId(), e);
            throw e;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeById(Long id) {
        log.info("开始删除用户，用户ID: {}", id);
        
        try {
            // 使用MyBatis-Plus的逻辑删除
            this.remove(new LambdaQueryWrapper<User>().eq(User::getId, id));
            log.info("用户删除成功，用户ID: {}", id);
        } catch (Exception e) {
            log.error("删除用户失败，用户ID: {}", id, e);
            throw e;
        }
    }

    @Override
    public User getById(Long id) {
        return this.getOne(new LambdaQueryWrapper<User>().eq(User::getId, id), false);
    }

    @Override
    public List<User> list(UserQueryDTO dto) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(dto.getUsername())) {
            wrapper.like(User::getUsername, dto.getUsername());
        }
        
        if (dto.getStatus() != null) {
            wrapper.eq(User::getStatus, dto.getStatus());
        }
        
        return this.list(wrapper);
    }

    @Override
    public IPage<User> page(UserQueryDTO dto) {
        Page<User> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(dto.getUsername())) {
            wrapper.like(User::getUsername, dto.getUsername());
        }
        
        if (dto.getStatus() != null) {
            wrapper.eq(User::getStatus, dto.getStatus());
        }
        
        return this.page(page, wrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public LoginVO login(LoginDTO dto) {
        log.info("开始用户登录，用户名: {}", dto.getUsername());
        
        // 根据用户名查询用户
        User user = this.getOne(new LambdaQueryWrapper<User>().eq(User::getUsername, dto.getUsername()), false);
        
        if (user == null) {
            log.warn("登录失败，用户不存在，用户名: {}", dto.getUsername());
            throw new ServiceException("用户名或密码错误");
        }
        
        // 从缓存中获取nonce（使用用户ID作为key）
        String cachedNonce = nonceCache.getIfPresent(String.valueOf(user.getId()));
        
        // 验证nonce是否存在且匹配
        if (cachedNonce == null || !cachedNonce.equals(dto.getNonce())) {
            log.warn("登录失败，随机盐验证失败，用户名: {}, 用户ID: {}", dto.getUsername(), user.getId());
            throw new ServiceException("随机盐验证失败");
        }
        
        // 验证密码（前端密码格式：MD5(MD5(明文密码 + 固定盐) + 随机盐)）
        if (!PasswordUtils.verifyPassword(dto.getPassword(), user.getPassword(), dto.getNonce())) {
            log.warn("登录失败，密码错误，用户名: {}, 用户ID: {}", dto.getUsername(), user.getId());
            throw new ServiceException("用户名或密码错误");
        }
        
        // 检查用户状态
        if (user.getStatus() != 1) {
            log.warn("登录失败，用户已被禁用，用户名: {}, 用户ID: {}", dto.getUsername(), user.getId());
            throw new ServiceException("用户已被禁用");
        }
        
        // 登录成功，使nonce失效（使用用户ID作为key）
        nonceCache.invalidate(String.valueOf(user.getId()));
        
        // 生成Token
        StpUtil.login(user.getId());
        String token = StpUtil.getTokenValue();
        
        // 构造返回对象
        LoginVO loginVO = new LoginVO();
        loginVO.setToken(token);
        
        // 创建用户信息对象（不包含密码）
        User userInfo = new User();
        userInfo.setId(user.getId());
        userInfo.setUsername(user.getUsername());
        userInfo.setNickname(user.getNickname());
        userInfo.setEmail(user.getEmail());
        userInfo.setPhone(user.getPhone());
        userInfo.setAvatar(user.getAvatar());
        userInfo.setStatus(user.getStatus());
        userInfo.setCreateTime(user.getCreateTime());
        
        loginVO.setUserInfo(userInfo);
        
        log.info("用户登录成功，用户名: {}, 用户ID: {}", dto.getUsername(), user.getId());
        return loginVO;
    }

    /**
     * 获取随机盐（Nonce）
     * 
     * @param username 用户名
     * @return 随机盐
     */
    public Map<String, String> getNonce(String username) {
        log.debug("开始获取随机盐，用户名: {}", username);
        
        // 根据用户名查询用户
        User user = this.getOne(new LambdaQueryWrapper<User>().eq(User::getUsername, username), false);
        
        if (user == null) {
            log.warn("获取随机盐失败，用户不存在，用户名: {}", username);
            throw new ServiceException("用户不存在");
        }
        
        try {
            // 生成新的随机盐
            String nonce = PasswordUtils.generateNonce();
            
            // 将nonce存入缓存（使用用户ID作为key，nonce作为value）
            nonceCache.put(String.valueOf(user.getId()), nonce);
            
            log.debug("随机盐生成成功，用户名: {}, 用户ID: {}", username, user.getId());
            
            // 返回随机盐
            Map<String, String> result = new HashMap<>();
            result.put("nonce", nonce);
            
            return result;
        } catch (Exception e) {
            log.error("获取随机盐失败，用户名: {}", username, e);
            throw e;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void bindRole(Long userId, List<Long> roleIds) {
        log.info("开始绑定用户角色，用户ID: {}, 角色数量: {}", userId, roleIds.size());
        
        try {
            // 删除原有关联
            userRoleMapper.delete(new LambdaQueryWrapper<UserRole>().eq(UserRole::getUserId, userId));
            
            // 新增关联
            if (roleIds != null && !roleIds.isEmpty()) {
                for (Long roleId : roleIds) {
                    UserRole userRole = UserRole.builder()
                            .userId(userId)
                            .roleId(roleId)
                            .build();
                    userRoleMapper.insert(userRole);
                }
            }
            
            log.info("用户角色绑定成功，用户ID: {}", userId);
        } catch (Exception e) {
            log.error("用户角色绑定失败，用户ID: {}", userId, e);
            throw e;
        }
    }
}
