package com.shfg.framework.user.config;

import cn.dev33.satoken.stp.StpInterface;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shfg.framework.dao.entity.Role;
import com.shfg.framework.dao.entity.RoleMenu;
import com.shfg.framework.dao.entity.UserRole;
import com.shfg.framework.dao.mapper.RoleMapper;
import com.shfg.framework.dao.mapper.RoleMenuMapper;
import com.shfg.framework.dao.mapper.UserRoleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Sa-Token权限实现类
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@Component
public class StpInterfaceImpl implements StpInterface {

    @Autowired
    private UserRoleMapper userRoleMapper;

    @Autowired
    private RoleMapper roleMapper;

    @Autowired
    private RoleMenuMapper roleMenuMapper;

    /**
     * 返回指定账号id所拥有的角色列表
     * 
     * @param loginId 账号id
     * @param loginType 账号类型
     * @return 角色标识列表
     */
    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        List<String> roleList = new ArrayList<>();
        
        try {
            // 查询用户角色关联
            List<UserRole> userRoles = userRoleMapper.selectList(
                    new LambdaQueryWrapper<UserRole>().eq(UserRole::getUserId, loginId));
            
            if (userRoles != null && !userRoles.isEmpty()) {
                // 获取角色ID列表
                List<Long> roleIds = userRoles.stream()
                        .map(UserRole::getRoleId)
                        .collect(Collectors.toList());
                
                // 查询角色信息
                List<Role> roles = roleMapper.selectBatchIds(roleIds);
                
                // 提取角色编码
                roleList = roles.stream()
                        .filter(role -> role.getStatus() == 1) // 只返回启用状态的角色
                        .map(Role::getCode)
                        .collect(Collectors.toList());
            }
        } catch (Exception e) {
            // 日志记录错误，但不抛出异常
            System.err.println("获取角色列表失败: " + e.getMessage());
        }
        
        return roleList;
    }

    /**
     * 返回指定账号id所拥有的权限码集合
     * 
     * @param loginId 账号id
     * @param loginType 账号类型
     * @return 权限码集合
     */
    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        List<String> permissionList = new ArrayList<>();
        
        try {
            // 查询用户角色关联
            List<UserRole> userRoles = userRoleMapper.selectList(
                    new LambdaQueryWrapper<UserRole>().eq(UserRole::getUserId, loginId));
            
            if (userRoles != null && !userRoles.isEmpty()) {
                // 获取角色ID列表
                List<Long> roleIds = userRoles.stream()
                        .map(UserRole::getRoleId)
                        .collect(Collectors.toList());
                
                // 查询角色菜单关联
                List<RoleMenu> roleMenus = roleMenuMapper.selectList(
                        new LambdaQueryWrapper<RoleMenu>().in(RoleMenu::getRoleId, roleIds));
                
                if (roleMenus != null && !roleMenus.isEmpty()) {
                    // 获取菜单ID列表
                    List<Long> menuIds = roleMenus.stream()
                            .map(RoleMenu::getMenuId)
                            .distinct()
                            .collect(Collectors.toList());
                    
                    // TODO: 这里需要查询菜单表获取permission字段
                    // 暂时返回空列表，后续完善
                }
            }
        } catch (Exception e) {
            // 日志记录错误，但不抛出异常
            System.err.println("获取权限列表失败: " + e.getMessage());
        }
        
        return permissionList;
    }
}
