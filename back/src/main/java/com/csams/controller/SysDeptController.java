package com.csams.controller;

import com.csams.common.Result;
import com.csams.entity.SysDept;
import com.csams.service.SysDeptService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 部门管理控制器
 */
@Tag(name = "部门管理", description = "部门CRUD操作")
@RestController
@RequestMapping("/api/dept")
@RequiredArgsConstructor
public class SysDeptController {

    private final SysDeptService sysDeptService;

    @Operation(summary = "获取部门树")
    @GetMapping("/tree")
    public Result<List<SysDept>> getDeptTree() {
        List<SysDept> deptTree = sysDeptService.getDeptTree();
        return Result.success(deptTree);
    }

    @Operation(summary = "获取所有部门列表")
    @GetMapping("/list")
    public Result<List<SysDept>> list() {
        List<SysDept> depts = sysDeptService.listAll();
        return Result.success(depts);
    }

    @Operation(summary = "根据ID查询部门")
    @GetMapping("/{id}")
    public Result<SysDept> getById(@PathVariable Long id) {
        SysDept dept = sysDeptService.getById(id);
        return Result.success(dept);
    }

    @Operation(summary = "根据父ID查询子部门")
    @GetMapping("/children/{parentId}")
    public Result<List<SysDept>> getChildren(@PathVariable Long parentId) {
        List<SysDept> depts = sysDeptService.listByParentId(parentId);
        return Result.success(depts);
    }

    @Operation(summary = "根据部门编码查询部门")
    @GetMapping("/code/{deptCode}")
    public Result<SysDept> getByDeptCode(@PathVariable String deptCode) {
        SysDept dept = sysDeptService.getByDeptCode(deptCode);
        return Result.success(dept);
    }

    @Operation(summary = "新增部门")
    @PostMapping
    public Result<Void> add(@RequestBody SysDept dept) {
        // 检查部门编码是否已存在
        if (sysDeptService.checkDeptCodeExists(dept.getDeptCode())) {
            return Result.error("部门编码已存在");
        }
        boolean success = sysDeptService.save(dept);
        return success ? Result.success() : Result.error("新增部门失败");
    }

    @Operation(summary = "更新部门")
    @PutMapping
    public Result<Void> update(@RequestBody SysDept dept) {
        boolean success = sysDeptService.updateById(dept);
        return success ? Result.success() : Result.error("更新部门失败");
    }

    @Operation(summary = "删除部门")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        // 检查是否有子部门
        if (sysDeptService.hasChildren(id)) {
            return Result.error("该部门下有子部门，请先删除子部门");
        }
        boolean success = sysDeptService.removeById(id);
        return success ? Result.success() : Result.error("删除部门失败");
    }

    @Operation(summary = "批量删除部门")
    @DeleteMapping("/batch")
    public Result<Void> deleteBatch(@RequestParam List<Long> ids) {
        boolean success = sysDeptService.removeByIds(ids);
        return success ? Result.success() : Result.error("批量删除部门失败");
    }

    @Operation(summary = "检查部门编码是否存在")
    @GetMapping("/check-code")
    public Result<Boolean> checkDeptCodeExists(@RequestParam String deptCode) {
        boolean exists = sysDeptService.checkDeptCodeExists(deptCode);
        return Result.success(exists);
    }

    @Operation(summary = "检查部门是否有子部门")
    @GetMapping("/has-children/{id}")
    public Result<Boolean> hasChildren(@PathVariable Long id) {
        boolean hasChildren = sysDeptService.hasChildren(id);
        return Result.success(hasChildren);
    }
}
