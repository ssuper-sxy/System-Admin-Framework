package com.shfg.framework.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shfg.framework.dao.entity.RoleMenu;
import org.apache.ibatis.annotations.Mapper;

/**
 * 角色菜单关联Mapper接口
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@Mapper
public interface RoleMenuMapper extends BaseMapper<RoleMenu> {
}
