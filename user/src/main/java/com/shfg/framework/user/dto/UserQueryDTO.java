package com.shfg.framework.user.dto;

import com.shfg.framework.common.request.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户查询DTO
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class UserQueryDTO extends PageRequest {

    /**
     * 用户名
     */
    private String username;

    /**
     * 状态：0-禁用，1-启用
     */
    private Integer status;
}
