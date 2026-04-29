package com.shfg.framework.common.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 基础实体类
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@Data
public class BaseEntity {

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 创建人
     */
    private String createBy;

    /**
     * 更新人
     */
    private String updateBy;
}
