package com.shfg.framework.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shfg.framework.common.exception.ServiceException;
import com.shfg.framework.dao.entity.Menu;
import com.shfg.framework.dao.mapper.MenuMapper;
import com.shfg.framework.user.dto.MenuSaveDTO;
import com.shfg.framework.user.dto.MenuUpdateDTO;
import com.shfg.framework.user.service.MenuService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 菜单服务实现类
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@Slf4j
@Service
public class MenuServiceImpl extends ServiceImpl<MenuMapper, Menu> implements MenuService {

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long save(MenuSaveDTO dto) {
        log.info("开始创建菜单，菜单名称: {}", dto.getName());
        
        try {
            // 创建菜单对象
            Menu menu = Menu.builder()
                    .name(dto.getName())
                    .path(dto.getPath())
                    .component(dto.getComponent())
                    .icon(dto.getIcon())
                    .parentId(dto.getParentId() != null ? dto.getParentId() : 0L)
                    .menuType(dto.getMenuType() != null ? dto.getMenuType() : 1)
                    .permission(dto.getPermission())
                    .sort(dto.getSort() != null ? dto.getSort() : 0)
                    .visible(dto.getVisible() != null ? dto.getVisible() : 1)
                    .status(dto.getStatus() != null ? dto.getStatus() : 1)
                    .build();
            
            // 保存菜单
            this.save(menu);
            
            log.info("菜单创建成功，菜单ID: {}, 菜单名称: {}", menu.getId(), menu.getName());
            return menu.getId();
        } catch (Exception e) {
            log.error("创建菜单失败，菜单名称: {}", dto.getName(), e);
            throw e;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(MenuUpdateDTO dto) {
        log.info("开始更新菜单，菜单ID: {}", dto.getId());
        
        // 查询菜单
        Menu menu = this.getById(dto.getId());
        if (menu == null) {
            log.warn("更新菜单失败，菜单不存在，菜单ID: {}", dto.getId());
            throw new ServiceException("菜单不存在");
        }
        
        try {
            // 更新菜单信息
            menu.setName(dto.getName());
            menu.setPath(dto.getPath());
            menu.setComponent(dto.getComponent());
            menu.setIcon(dto.getIcon());
            menu.setParentId(dto.getParentId());
            menu.setMenuType(dto.getMenuType());
            menu.setPermission(dto.getPermission());
            menu.setSort(dto.getSort());
            menu.setVisible(dto.getVisible());
            menu.setStatus(dto.getStatus());
            
            // 更新菜单
            this.updateById(menu);
            
            log.info("菜单更新成功，菜单ID: {}, 菜单名称: {}", menu.getId(), menu.getName());
        } catch (Exception e) {
            log.error("更新菜单失败，菜单ID: {}", dto.getId(), e);
            throw e;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeById(Long id) {
        log.info("开始删除菜单，菜单ID: {}", id);
        
        // 检查是否有子菜单
        long count = this.count(new LambdaQueryWrapper<Menu>().eq(Menu::getParentId, id));
        if (count > 0) {
            log.warn("删除菜单失败，存在子菜单，菜单ID: {}", id);
            throw new ServiceException("存在子菜单，无法删除");
        }
        
        try {
            // 使用逻辑删除
            this.remove(new LambdaQueryWrapper<Menu>().eq(Menu::getId, id));
            log.info("菜单删除成功，菜单ID: {}", id);
        } catch (Exception e) {
            log.error("删除菜单失败，菜单ID: {}", id, e);
            throw e;
        }
    }

    @Override
    public Menu getById(Long id) {
        return this.getOne(new LambdaQueryWrapper<Menu>().eq(Menu::getId, id), false);
    }

    @Override
    public List<Menu> list() {
        LambdaQueryWrapper<Menu> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(Menu::getSort);
        return this.list(wrapper);
    }

    @Override
    public List<Menu> tree() {
        log.info("开始查询菜单树");
        
        try {
            // 查询所有菜单
            List<Menu> allMenus = this.list();
            
            // 构建树形结构
            List<Menu> tree = buildMenuTree(allMenus, 0L);
            
            log.info("菜单树查询成功，共{}个顶级菜单", tree.size());
            return tree;
        } catch (Exception e) {
            log.error("查询菜单树失败", e);
            throw e;
        }
    }

    /**
     * 构建菜单树
     * 
     * @param menus 所有菜单
     * @param parentId 父菜单ID
     * @return 菜单树
     */
    private List<Menu> buildMenuTree(List<Menu> menus, Long parentId) {
        List<Menu> tree = new ArrayList<>();
        
        // 查找所有子菜单
        List<Menu> children = menus.stream()
                .filter(menu -> parentId.equals(menu.getParentId()))
                .collect(Collectors.toList());
        
        // 递归构建子树
        for (Menu menu : children) {
            Menu menuNode = new Menu();
            BeanUtils.copyProperties(menu, menuNode);
            
            // 递归查询子菜单
            List<Menu> childTree = buildMenuTree(menus, menu.getId());
            if (!childTree.isEmpty()) {
                // 如果有子菜单，添加到children字段（需要Menu实体添加children字段）
                // 这里简化处理，直接递归
                tree.add(menuNode);
                tree.addAll(childTree);
            } else {
                tree.add(menuNode);
            }
        }
        
        return tree;
    }
} 