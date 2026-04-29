package com.shfg.framework.common.constant;

/**
 * 角色常量类
 * 
 * @author SHFG
 * @since 2024-01-01
 */
public class RoleConstant {

    /**
     * 超级管理员角色编码
     */
    public static final String ADMIN = "admin";

    /**
     * 普通用户角色编码
     */
    public static final String USER = "user";

    /**
     * 私有构造函数，防止实例化
     */
    private RoleConstant() {
        throw new UnsupportedOperationException("Constant class cannot be instantiated");
    }
}
