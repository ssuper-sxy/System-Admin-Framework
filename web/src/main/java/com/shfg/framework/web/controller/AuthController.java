package com.shfg.framework.web.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.shfg.framework.common.result.Result;
import com.shfg.framework.dao.entity.User;
import com.shfg.framework.user.dto.LoginDTO;
import com.shfg.framework.user.dto.LoginVO;
import com.shfg.framework.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 认证控制器
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@Slf4j
@RestController
@RequestMapping("/api/auth")
@Tag(name = "认证管理", description = "用户登录、登出、获取用户信息等接口")
public class AuthController {

    @Autowired
    private UserService userService;

    /**
     * 用户登录
     * 
     * @param dto 登录DTO
     * @return 登录信息
     */
    @PostMapping("/login")
    @Operation(summary = "用户登录", description = "用户登录接口，返回Token")
    public Result<LoginVO> login(@Valid @RequestBody LoginDTO dto) {
        LoginVO loginVO = userService.login(dto);
        return Result.success(loginVO);
    }

    /**
     * 用户登出
     * 
     * @return 登出结果
     */
    @PostMapping("/logout")
    @Operation(summary = "用户登出", description = "用户登出接口，清除Token")
    public Result<Void> logout() {
        StpUtil.logout();
        return Result.success(null);
    }

    /**
     * 获取当前用户信息
     * 
     * @return 当前用户信息
     */
    @GetMapping("/user/info")
    @Operation(summary = "获取当前用户信息", description = "获取当前登录用户信息")
    public Result<User> getUserInfo() {
        long userId = StpUtil.getLoginIdAsLong();
        User user = userService.getById(userId);
        return Result.success(user);
    }

    /**
     * 获取随机盐（Nonce）
     * 
     * @param username 用户名
     * @return 随机盐
     */
    @GetMapping("/nonce")
    @Operation(summary = "获取随机盐", description = "登录前获取随机盐用于密码加密")
    public Result<java.util.Map<String, String>> getNonce(@RequestParam String username) {
        java.util.Map<String, String> result = userService.getNonce(username);
        return Result.success(result);
    }
}
