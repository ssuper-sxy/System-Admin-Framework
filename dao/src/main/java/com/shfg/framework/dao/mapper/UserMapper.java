package com.shfg.framework.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shfg.framework.dao.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户Mapper接口
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
}
