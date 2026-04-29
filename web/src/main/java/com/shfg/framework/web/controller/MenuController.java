package com.shfg.framework.web.controller;

import com.shfg.framework.common.result.Result;
import com.shfg.framework.dao.entity.Menu;
import com.shfg.framework.user.dto.MenuSaveDTO;
import com.shfg.framework.user.dto.MenuUpdateDTO;
import com.shfg.framework.user.service.MenuService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 菜单控制器
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@Tag(name = "菜单管理", description = "菜单管理接口")
@RestController
@RequestMapping("/api/menu")
public class MenuController {

    @Autowired
    private MenuService menuService;

    @Operation(summary = "新增菜单", description = "新增菜单")
    @PostMapping
    public Result<Long> save(@Valid @RequestBody MenuSaveDTO dto) {
        Long id = menuService.save(dto);
        return Result.success(id);
    }

    @Operation(summary = "更新菜单", description = "更新菜单")
    @PutMapping
    public Result<Void> update(@Valid @RequestBody MenuUpdateDTO dto) {
        menuService.update(dto);
        return Result.success(null);
    }

    @Operation(summary = "删除菜单", description = "删除菜单")
    @DeleteMapping("/{id}")
    public Result<Void> removeById(@PathVariable Long id) {
        menuService.removeById(id);
        return Result.success(null);
    }

    @Operation(summary = "查询菜单详情", description = "根据ID查询菜单详情")
    @GetMapping("/{id}")
    public Result<Menu> getById(@PathVariable Long id) {
        Menu menu = menuService.getById(id);
        return Result.success(menu);
    }

    @Operation(summary = "查询菜单列表", description = "查询所有菜单列表")
    @GetMapping("/list")
    public Result<List<Menu>> list() {
        List<Menu> list = menuService.list();
        return Result.success(list);
    }

    @Operation(summary = "查询菜单树", description = "查询菜单树形结构")
    @GetMapping("/tree")
    public Result<List<Menu>> tree() {
        List<Menu> tree = menuService.tree();
        return Result.success(tree);
    }
}
