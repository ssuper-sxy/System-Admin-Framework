package com.shfg.framework.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.shfg.framework.dao.entity.Menu;
import com.shfg.framework.user.dto.MenuSaveDTO;
import com.shfg.framework.user.dto.MenuUpdateDTO;

import java.util.List;

/**
 * 菜单服务接口
 * 
 * @author SHFG
 * @since 2024-01-01
 */
public interface MenuService extends IService<Menu> {

    /**
     * 新增菜单
     * 
     * @param dto 菜单新增DTO
     * @return 菜单ID
     */
    Long save(MenuSaveDTO dto);

    /**
     * 更新菜单
     * 
     * @param dto 菜单更新DTO
     */
    void update(MenuUpdateDTO dto);

    /**
     * 删除菜单
     * 
     * @param id 菜单ID
     */
    void removeById(Long id);

    /**
     * 根据ID查询菜单
     * 
     * @param id 菜单ID
     * @return 菜单信息
     */
    Menu getById(Long id);

    /**
     * 查询菜单列表
     * 
     * @return 菜单列表
     */
    List<Menu> list();

    /**
     * 查询菜单树形结构
     * 
     * @return 菜单树
     */
    List<Menu> tree();
} 