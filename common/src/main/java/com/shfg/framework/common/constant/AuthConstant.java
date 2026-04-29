package com.shfg.framework.common.constant;

/**
 * 认证相关常量
 * 
 * @author SHFG
 * @since 2024-01-01
 */
public class AuthConstant {

    /**
     * 前后端约定的固定盐
     */
    public static final String SALT = "FRAMEWORK_SERVER_2025";

    /**
     * 随机盐长度
     */
    public static final int NONCE_LENGTH = 32;

    /**
     * Token前缀
     */
    public static final String TOKEN_PREFIX = "Bearer ";
}
