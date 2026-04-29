package com.shfg.framework.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shfg.framework.dao.entity.UserRole;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户角色关联Mapper接口
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@Mapper
public interface UserRoleMapper extends BaseMapper<UserRole> {
}
