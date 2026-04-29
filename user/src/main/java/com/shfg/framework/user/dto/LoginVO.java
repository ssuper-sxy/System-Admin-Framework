package com.shfg.framework.user.dto;

import com.shfg.framework.dao.entity.User;
import lombok.Data;

/**
 * 登录返回VO
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@Data
public class LoginVO {

    /**
     * Token
     */
    private String token;

    /**
     * 用户信息
     */
    private User userInfo;
}
