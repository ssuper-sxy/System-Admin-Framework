package com.shfg.framework.user.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 登录DTO
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@Data
public class LoginDTO {

    /**
     * 用户名
     */
    @NotBlank(message = "用户名不能为空")
    private String username;

    /**
     * 密码
     */
    @NotBlank(message = "密码不能为空")
    private String password;

    /**
     * 随机盐（从前端获取nonce接口获取）
     */
    @NotBlank(message = "随机盐不能为空")
    private String nonce;
}
