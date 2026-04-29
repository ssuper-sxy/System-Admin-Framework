package com.shfg.framework.web.controller;

import com.shfg.framework.common.result.Result;
import com.shfg.framework.dao.entity.Role;
import com.shfg.framework.user.dto.RoleSaveDTO;
import com.shfg.framework.user.dto.RoleUpdateDTO;
import com.shfg.framework.user.service.RoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 角色控制器
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@Tag(name = "角色管理", description = "角色管理接口")
@RestController
@RequestMapping("/api/role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @Operation(summary = "新增角色", description = "新增角色")
    @PostMapping
    public Result<Long> save(@Valid @RequestBody RoleSaveDTO dto) {
        Long id = roleService.save(dto);
        return Result.success(id);
    }

    @Operation(summary = "更新角色", description = "更新角色")
    @PutMapping
    public Result<Void> update(@Valid @RequestBody RoleUpdateDTO dto) {
        roleService.update(dto);
        return Result.success(null);
    }

    @Operation(summary = "删除角色", description = "删除角色")
    @DeleteMapping("/{id}")
    public Result<Void> removeById(@PathVariable Long id) {
        roleService.removeById(id);
        return Result.success(null);
    }

    @Operation(summary = "查询角色详情", description = "根据ID查询角色详情")
    @GetMapping("/{id}")
    public Result<Role> getById(@PathVariable Long id) {
        Role role = roleService.getById(id);
        return Result.success(role);
    }

    @Operation(summary = "查询角色列表", description = "查询所有角色列表")
    @GetMapping("/list")
    public Result<List<Role>> list() {
        List<Role> list = roleService.list();
        return Result.success(list);
    }

    @Operation(summary = "分配菜单权限", description = "为角色分配菜单权限")
    @PostMapping("/{roleId}/menu")
    public Result<Void> assignMenu(@PathVariable Long roleId, @RequestBody List<Long> menuIds) {
        roleService.assignMenu(roleId, menuIds);
        return Result.success(null);
    }
}
