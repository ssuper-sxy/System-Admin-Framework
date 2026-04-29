package com.shfg.framework.web.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.shfg.framework.common.result.PageResult;
import com.shfg.framework.common.result.Result;
import com.shfg.framework.dao.entity.User;
import com.shfg.framework.user.dto.UserQueryDTO;
import com.shfg.framework.user.dto.UserSaveDTO;
import com.shfg.framework.user.dto.UserUpdateDTO;
import com.shfg.framework.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户控制器
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 新增用户
     * 
     * @param dto 用户新增DTO
     * @return 用户ID
     */
    @PostMapping
    public Result<Long> save(@Valid @RequestBody UserSaveDTO dto) {
        Long id = userService.save(dto);
        return Result.success(id);
    }

    /**
     * 更新用户
     * 
     * @param id 用户ID
     * @param dto 用户更新DTO
     * @return 操作结果
     */
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @Valid @RequestBody UserUpdateDTO dto) {
        dto.setId(id);
        userService.update(dto);
        return Result.success(null);
    }

    /**
     * 删除用户
     * 
     * @param id 用户ID
     * @return 操作结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        userService.removeById(id);
        return Result.success(null);
    }

    /**
     * 查询用户详情
     * 
     * @param id 用户ID
     * @return 用户信息
     */
    @GetMapping("/{id}")
    public Result<User> getById(@PathVariable Long id) {
        User user = userService.getById(id);
        return Result.success(user);
    }

    /**
     * 查询用户列表
     * 
     * @param dto 查询条件
     * @return 用户列表
     */
    @GetMapping("/list")
    public Result<List<User>> list(UserQueryDTO dto) {
        List<User> list = userService.list(dto);
        return Result.success(list);
    }

    /**
     * 分页查询用户
     * 
     * @param dto 查询条件
     * @return 用户分页列表
     */
    @GetMapping("/page")
    public Result<PageResult<User>> page(UserQueryDTO dto) {
        IPage<User> page = userService.page(dto);
        PageResult<User> result = PageResult.of(
                page.getRecords(),
                page.getTotal(),
                dto.getPageNum(),
                dto.getPageSize()
        );
        return Result.success(result);
    }
}
