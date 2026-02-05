package com.csams.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csams.common.Result;
import com.csams.entity.SysRole;
import com.csams.service.SysRoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 角色管理控制器
 */
@Tag(name = "角色管理", description = "角色CRUD操作")
@RestController
@RequestMapping("/api/role")
@RequiredArgsConstructor
public class SysRoleController {

    private final SysRoleService sysRoleService;

    @Operation(summary = "分页查询角色列表")
    @GetMapping("/page")
    public Result<Page<SysRole>> page(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestParam(required = false) String roleName) {
        Page<SysRole> page = sysRoleService.page(current, size, roleName);
        return Result.success(page);
    }

    @Operation(summary = "根据ID查询角色")
    @GetMapping("/{id}")
    public Result<SysRole> getById(@PathVariable Long id) {
        SysRole role = sysRoleService.getById(id);
        return Result.success(role);
    }

    @Operation(summary = "获取所有角色")
    @GetMapping("/list")
    public Result<List<SysRole>> list() {
        List<SysRole> roles = sysRoleService.listAll();
        return Result.success(roles);
    }

    @Operation(summary = "根据角色编码查询角色")
    @GetMapping("/code/{roleCode}")
    public Result<SysRole> getByRoleCode(@PathVariable String roleCode) {
        SysRole role = sysRoleService.getByRoleCode(roleCode);
        return Result.success(role);
    }

    @Operation(summary = "根据用户ID查询角色列表")
    @GetMapping("/user/{userId}")
    public Result<List<SysRole>> getRolesByUserId(@PathVariable Long userId) {
        List<SysRole> roles = sysRoleService.getRolesByUserId(userId);
        return Result.success(roles);
    }

    @Operation(summary = "新增角色")
    @PostMapping
    public Result<Void> add(@RequestBody SysRole role) {
        boolean success = sysRoleService.save(role);
        return success ? Result.success() : Result.error("新增角色失败");
    }

    @Operation(summary = "更新角色")
    @PutMapping
    public Result<Void> update(@RequestBody SysRole role) {
        boolean success = sysRoleService.updateById(role);
        return success ? Result.success() : Result.error("更新角色失败");
    }

    @Operation(summary = "删除角色")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        boolean success = sysRoleService.removeById(id);
        return success ? Result.success() : Result.error("删除角色失败");
    }

    @Operation(summary = "批量删除角色")
    @DeleteMapping("/batch")
    public Result<Void> deleteBatch(@RequestParam List<Long> ids) {
        boolean success = sysRoleService.removeByIds(ids);
        return success ? Result.success() : Result.error("批量删除角色失败");
    }

    @Operation(summary = "分配角色菜单权限")
    @PostMapping("/{roleId}/menus")
    public Result<Void> assignMenus(
            @PathVariable Long roleId,
            @RequestBody List<Long> menuIds) {
        sysRoleService.assignMenus(roleId, menuIds);
        return Result.success();
    }

    @Operation(summary = "获取角色已分配的菜单ID列表")
    @GetMapping("/{roleId}/menus")
    public Result<List<Long>> getRoleMenuIds(@PathVariable Long roleId) {
        List<Long> menuIds = sysRoleService.getRoleMenuIds(roleId);
        return Result.success(menuIds);
    }
}
