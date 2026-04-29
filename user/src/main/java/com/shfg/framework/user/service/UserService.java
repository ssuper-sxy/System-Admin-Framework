package com.shfg.framework.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.shfg.framework.dao.entity.User;
import com.shfg.framework.user.dto.LoginDTO;
import com.shfg.framework.user.dto.LoginVO;
import com.shfg.framework.user.dto.UserQueryDTO;
import com.shfg.framework.user.dto.UserSaveDTO;
import com.shfg.framework.user.dto.UserUpdateDTO;

import java.util.List;
import java.util.Map;

/**
 * 用户服务接口
 * 
 * @author SHFG
 * @since 2024-01-01
 */
public interface UserService extends IService<User> {

    /**
     * 新增用户
     * 
     * @param dto 用户新增DTO
     * @return 用户ID
     */
    Long save(UserSaveDTO dto);

    /**
     * 更新用户
     * 
     * @param dto 用户更新DTO
     */
    void update(UserUpdateDTO dto);

    /**
     * 删除用户
     * 
     * @param id 用户ID
     */
    void removeById(Long id);

    /**
     * 根据ID查询用户
     * 
     * @param id 用户ID
     * @return 用户信息
     */
    User getById(Long id);

    /**
     * 查询用户列表
     * 
     * @param dto 查询条件
     * @return 用户列表
     */
    List<User> list(UserQueryDTO dto);

    /**
     * 分页查询用户
     * 
     * @param dto 查询条件
     * @return 用户分页列表
     */
    com.baomidou.mybatisplus.core.metadata.IPage<User> page(UserQueryDTO dto);

    /**
     * 用户登录
     * 
     * @param dto 登录DTO
     * @return 登录信息
     */
    LoginVO login(LoginDTO dto);

    /**
     * 获取随机盐（Nonce）
     * 
     * @param username 用户名
     * @return 随机盐
     */
    Map<String, String> getNonce(String username);

    /**
     * 绑定用户角色
     * 
     * @param userId 用户ID
     * @param roleIds 角色ID列表
     */
    void bindRole(Long userId, List<Long> roleIds);
}
