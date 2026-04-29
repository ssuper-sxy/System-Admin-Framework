package com.shfg.framework.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.shfg.framework.dao.entity.Role;
import com.shfg.framework.user.dto.RoleSaveDTO;
import com.shfg.framework.user.dto.RoleUpdateDTO;

import java.util.List;

/**
 * 角色服务接口
 * 
 * @author SHFG
 * @since 2024-01-01
 */
public interface RoleService extends IService<Role> {

    /**
     * 新增角色
     * 
     * @param dto 角色新增DTO
     * @return 角色ID
     */
    Long save(RoleSaveDTO dto);

    /**
     * 更新角色
     * 
     * @param dto 角色更新DTO
     */
    void update(RoleUpdateDTO dto);

    /**
     * 删除角色
     * 
     * @param id 角色ID
     */
    void removeById(Long id);

    /**
     * 根据ID查询角色
     * 
     * @param id 角色ID
     * @return 角色信息
     */
    Role getById(Long id);

    /**
     * 查询角色列表
     * 
     * @return 角色列表
     */
    List<Role> list();

    /**
     * 分配菜单权限
     * 
     * @param roleId 角色ID
     * @param menuIds 菜单ID列表
     */
    void assignMenu(Long roleId, List<Long> menuIds);
}
