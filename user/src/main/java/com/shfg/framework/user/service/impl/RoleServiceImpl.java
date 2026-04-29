package com.shfg.framework.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shfg.framework.common.exception.ServiceException;
import com.shfg.framework.dao.entity.Role;
import com.shfg.framework.dao.entity.RoleMenu;
import com.shfg.framework.dao.mapper.RoleMapper;
import com.shfg.framework.dao.mapper.RoleMenuMapper;
import com.shfg.framework.user.dto.RoleSaveDTO;
import com.shfg.framework.user.dto.RoleUpdateDTO;
import com.shfg.framework.user.service.RoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 角色服务实现类
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@Slf4j
@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {

    @Autowired
    private RoleMenuMapper roleMenuMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long save(RoleSaveDTO dto) {
        log.info("开始创建角色，角色名称: {}", dto.getName());
        
        try {
            // 检查角色编码是否已存在
            long count = this.count(new LambdaQueryWrapper<Role>().eq(Role::getCode, dto.getCode()));
            if (count > 0) {
                log.warn("创建角色失败，角色编码已存在，角色编码: {}", dto.getCode());
                throw new ServiceException("角色编码已存在");
            }
            
            // 创建角色对象
            Role role = Role.builder()
                    .name(dto.getName())
                    .code(dto.getCode())
                    .remark(dto.getRemark())
                    .status(dto.getStatus() != null ? dto.getStatus() : 1)
                    .build();
            
            // 保存角色
            this.save(role);
            
            log.info("角色创建成功，角色ID: {}, 角色名称: {}", role.getId(), role.getName());
            return role.getId();
        } catch (Exception e) {
            log.error("创建角色失败，角色名称: {}", dto.getName(), e);
            throw e;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(RoleUpdateDTO dto) {
        log.info("开始更新角色，角色ID: {}", dto.getId());
        
        // 查询角色
        Role role = this.getById(dto.getId());
        if (role == null) {
            log.warn("更新角色失败，角色不存在，角色ID: {}", dto.getId());
            throw new ServiceException("角色不存在");
        }
        
        try {
            // 检查角色编码是否与其他角色冲突
            long count = this.count(new LambdaQueryWrapper<Role>()
                    .eq(Role::getCode, dto.getCode())
                    .ne(Role::getId, dto.getId()));
            if (count > 0) {
                log.warn("更新角色失败，角色编码已存在，角色编码: {}", dto.getCode());
                throw new ServiceException("角色编码已存在");
            }
            
            // 更新角色信息
            role.setName(dto.getName());
            role.setCode(dto.getCode());
            role.setRemark(dto.getRemark());
            role.setStatus(dto.getStatus());
            
            // 更新角色
            this.updateById(role);
            
            log.info("角色更新成功，角色ID: {}, 角色名称: {}", role.getId(), role.getName());
        } catch (Exception e) {
            log.error("更新角色失败，角色ID: {}", dto.getId(), e);
            throw e;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeById(Long id) {
        log.info("开始删除角色，角色ID: {}", id);
        
        // 查询角色
        Role role = this.getById(id);
        if (role == null) {
            log.warn("删除角色失败，角色不存在，角色ID: {}", id);
            throw new ServiceException("角色不存在");
        }
        
        try {
            // 使用逻辑删除
            this.remove(new LambdaQueryWrapper<Role>().eq(Role::getId, id));
            log.info("角色删除成功，角色ID: {}", id);
        } catch (Exception e) {
            log.error("删除角色失败，角色ID: {}", id, e);
            throw e;
        }
    }

    @Override
    public Role getById(Long id) {
        return this.getOne(new LambdaQueryWrapper<Role>().eq(Role::getId, id), false);
    }

    @Override
    public List<Role> list() {
        return this.list(new LambdaQueryWrapper<>());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void assignMenu(Long roleId, List<Long> menuIds) {
        log.info("开始分配角色菜单权限，角色ID: {}, 菜单数量: {}", roleId, menuIds.size());
        
        try {
            // 删除原有关联
            roleMenuMapper.delete(new LambdaQueryWrapper<RoleMenu>().eq(RoleMenu::getRoleId, roleId));
            
            // 新增关联
            if (menuIds != null && !menuIds.isEmpty()) {
                for (Long menuId : menuIds) {
                    RoleMenu roleMenu = RoleMenu.builder()
                            .roleId(roleId)
                            .menuId(menuId)
                            .build();
                    roleMenuMapper.insert(roleMenu);
                }
            }
            
            log.info("角色菜单权限分配成功，角色ID: {}", roleId);
        } catch (Exception e) {
            log.error("角色菜单权限分配失败，角色ID: {}", roleId, e);
            throw e;
        }
    }
}
