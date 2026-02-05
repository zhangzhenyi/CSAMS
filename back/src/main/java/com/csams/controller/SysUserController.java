package com.csams.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csams.common.Result;
import com.csams.entity.SysRole;
import com.csams.entity.SysUser;
import com.csams.service.SysRoleService;
import com.csams.service.SysUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户Controller
 */
@Tag(name = "用户管理", description = "用户相关接口")
@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class SysUserController {

    private final SysUserService sysUserService;
    private final SysRoleService sysRoleService;
    private final PasswordEncoder passwordEncoder;

    /**
     * 根据ID查询用户
     */
    @Operation(summary = "根据ID查询用户")
    @GetMapping("/{id}")
    public Result<SysUser> getById(@PathVariable Long id) {
        SysUser user = sysUserService.getById(id);
        return Result.success(user);
    }

    /**
     * 根据用户名查询用户
     */
    @Operation(summary = "根据用户名查询用户")
    @GetMapping("/username/{userName}")
    public Result<SysUser> getByUserName(@PathVariable String userName) {
        SysUser user = sysUserService.getByUserName(userName);
        return Result.success(user);
    }

    /**
     * 分页查询用户
     */
    @Operation(summary = "分页查询用户")
    @GetMapping("/page")
    public Result<Page<SysUser>> page(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestParam(required = false) String userName,
            @RequestParam(required = false) String realName) {
        Page<SysUser> page = sysUserService.page(current, size, userName, realName);
        return Result.success(page);
    }

    /**
     * 新增用户
     */
    @Operation(summary = "新增用户")
    @PostMapping
    public Result<Void> add(@RequestBody SysUser user) {
        // 加密密码
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        boolean success = sysUserService.saveUser(user);
        return success ? Result.success() : Result.error("新增用户失败，用户名可能已存在");
    }

    /**
     * 更新用户
     */
    @Operation(summary = "更新用户")
    @PutMapping
    public Result<Void> update(@RequestBody SysUser user) {
        // 如果提供了密码，就加密并更新
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        boolean success = sysUserService.updateUser(user);
        return success ? Result.success() : Result.error("更新用户失败，用户名可能已存在");
    }

    /**
     * 删除用户
     */
    @Operation(summary = "删除用户")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        boolean success = sysUserService.removeById(id);
        return success ? Result.success() : Result.error("删除用户失败");
    }

    /**
     * 批量删除用户
     */
    @Operation(summary = "批量删除用户")
    @DeleteMapping("/batch")
    public Result<Void> deleteBatch(@RequestParam List<Long> ids) {
        boolean success = sysUserService.removeByIds(ids);
        return success ? Result.success() : Result.error("批量删除用户失败");
    }

    /**
     * 根据用户ID查询角色列表
     */
    @Operation(summary = "根据用户ID查询角色列表")
    @GetMapping("/{userId}/roles")
    public Result<List<SysRole>> getRolesByUserId(@PathVariable Long userId) {
        List<SysRole> roles = sysRoleService.getRolesByUserId(userId);
        return Result.success(roles);
    }

    /**
     * 分配用户角色
     */
    @Operation(summary = "分配用户角色")
    @PostMapping("/{userId}/roles")
    public Result<Void> assignRoles(
            @PathVariable Long userId,
            @RequestBody List<Long> roleIds) {
        sysUserService.assignRoles(userId, roleIds);
        return Result.success();
    }

    /**
     * 获取用户已分配的角色ID列表
     */
    @Operation(summary = "获取用户已分配的角色ID列表")
    @GetMapping("/{userId}/role-ids")
    public Result<List<Long>> getUserRoleIds(@PathVariable Long userId) {
        List<Long> roleIds = sysUserService.getUserRoleIds(userId);
        return Result.success(roleIds);
    }

    /**
     * 更新用户密码
     */
    @Operation(summary = "更新用户密码")
    @PutMapping("/updatePassword")
    public Result<Void> updatePassword(
            @RequestParam String userName,
            @RequestParam String password) {
        SysUser user = sysUserService.getByUserName(userName);
        if (user == null) {
            return Result.error("用户不存在");
        }
        user.setPassword(passwordEncoder.encode(password));
        boolean success = sysUserService.updateById(user);
        return success ? Result.success() : Result.error("更新密码失败");
    }

    /**
     * 重置admin用户密码为Admin@123
     */
    @Operation(summary = "重置admin用户密码")
    @PostMapping("/resetAdminPassword")
    public Result<Void> resetAdminPassword() {
        SysUser user = sysUserService.getByUserName("admin");
        if (user == null) {
            return Result.error("admin用户不存在");
        }
        user.setPassword(passwordEncoder.encode("Admin@123"));
        boolean success = sysUserService.updateById(user);
        return success ? Result.success() : Result.error("重置密码失败");
    }
}
