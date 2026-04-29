package com.shfg.framework.user.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 角色新增DTO
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@Data
public class RoleSaveDTO {

    /**
     * 角色名称
     */
    @NotBlank(message = "角色名称不能为空")
    private String name;

    /**
     * 角色编码
     */
    @NotBlank(message = "角色编码不能为空")
    private String code;

    /**
     * 备注
     */
    private String remark;

    /**
     * 状态：0-禁用，1-启用
     */
    private Integer status;
}
