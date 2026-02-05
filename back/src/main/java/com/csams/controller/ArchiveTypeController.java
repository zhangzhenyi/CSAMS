package com.csams.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csams.common.Result;
import com.csams.entity.ArchiveType;
import com.csams.service.ArchiveTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 档案类型管理控制器
 */
@Tag(name = "档案类型管理", description = "档案类型CRUD操作")
@RestController
@RequestMapping("/api/archiveType")
@RequiredArgsConstructor
public class ArchiveTypeController {

    private final ArchiveTypeService archiveTypeService;

    @Operation(summary = "分页查询档案类型列表")
    @GetMapping("/page")
    public Result<Page<ArchiveType>> page(@RequestParam(defaultValue = "1") Long current,
                                           @RequestParam(defaultValue = "10") Long size,
                                           @RequestParam(required = false) String typeName) {
        Page<ArchiveType> page = archiveTypeService.page(current, size, typeName);
        return Result.success(page);
    }

    @Operation(summary = "根据ID查询档案类型")
    @GetMapping("/{id}")
    public Result<ArchiveType> getById(@PathVariable Long id) {
        ArchiveType archiveType = archiveTypeService.getById(id);
        return Result.success(archiveType);
    }

    @Operation(summary = "新增档案类型")
    @PostMapping
    public Result<Void> add(@RequestBody ArchiveType archiveType) {
        archiveTypeService.save(archiveType);
        return Result.success();
    }

    @Operation(summary = "更新档案类型")
    @PutMapping
    public Result<Void> update(@RequestBody ArchiveType archiveType) {
        archiveTypeService.updateById(archiveType);
        return Result.success();
    }

    @Operation(summary = "删除档案类型")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        archiveTypeService.removeById(id);
        return Result.success();
    }
}
