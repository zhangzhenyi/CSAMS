package com.csams.controller;

import com.csams.common.Result;
import com.csams.entity.SysMenu;
import com.csams.service.SysMenuService;
import com.csams.vo.MenuVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 菜单管理控制器
 */
@Tag(name = "菜单管理", description = "菜单CRUD操作")
@RestController
@RequestMapping("/api/menu")
@RequiredArgsConstructor
public class SysMenuController {

    private final SysMenuService sysMenuService;

    @Operation(summary = "获取菜单树")
    @GetMapping("/tree")
    public Result<List<MenuVO>> getMenuTree() {
        List<MenuVO> menuTree = sysMenuService.getMenuTree();
        return Result.success(menuTree);
    }

    @Operation(summary = "获取所有菜单列表")
    @GetMapping("/list")
    public Result<List<SysMenu>> list() {
        List<SysMenu> menus = sysMenuService.listAll();
        return Result.success(menus);
    }

    @Operation(summary = "根据ID查询菜单")
    @GetMapping("/{id}")
    public Result<SysMenu> getById(@PathVariable Long id) {
        SysMenu menu = sysMenuService.getById(id);
        return Result.success(menu);
    }

    @Operation(summary = "根据父ID查询子菜单")
    @GetMapping("/children/{parentId}")
    public Result<List<SysMenu>> getChildren(@PathVariable Long parentId) {
        List<SysMenu> menus = sysMenuService.listByParentId(parentId);
        return Result.success(menus);
    }

    @Operation(summary = "根据角色ID查询菜单")
    @GetMapping("/role/{roleId}")
    public Result<List<SysMenu>> getMenusByRoleId(@PathVariable Long roleId) {
        List<SysMenu> menus = sysMenuService.listByRoleId(roleId);
        return Result.success(menus);
    }

    @Operation(summary = "根据用户ID查询菜单树")
    @GetMapping("/user/{userId}")
    public Result<List<MenuVO>> getMenuTreeByUserId(@PathVariable Long userId) {
        List<MenuVO> menuTree = sysMenuService.getMenuTreeByUserId(userId);
        return Result.success(menuTree);
    }

    @Operation(summary = "新增菜单")
    @PostMapping
    public Result<Void> add(@RequestBody SysMenu menu) {
        boolean success = sysMenuService.save(menu);
        return success ? Result.success() : Result.error("新增菜单失败");
    }

    @Operation(summary = "更新菜单")
    @PutMapping
    public Result<Void> update(@RequestBody SysMenu menu) {
        boolean success = sysMenuService.updateById(menu);
        return success ? Result.success() : Result.error("更新菜单失败");
    }

    @Operation(summary = "删除菜单")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        // 检查是否有子菜单
        List<SysMenu> children = sysMenuService.listByParentId(id);
        if (!children.isEmpty()) {
            return Result.error("该菜单下有子菜单，请先删除子菜单");
        }
        boolean success = sysMenuService.removeById(id);
        return success ? Result.success() : Result.error("删除菜单失败");
    }

    @Operation(summary = "批量删除菜单")
    @DeleteMapping("/batch")
    public Result<Void> deleteBatch(@RequestParam List<Long> ids) {
        boolean success = sysMenuService.removeByIds(ids);
        return success ? Result.success() : Result.error("批量删除菜单失败");
    }

    @Operation(summary = "检查路由路径是否存在")
    @GetMapping("/check-path")
    public Result<Boolean> checkPathExists(@RequestParam String path) {
        boolean exists = sysMenuService.checkPathExists(path);
        return Result.success(exists);
    }
}
