package com.csams.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csams.common.Result;
import com.csams.entity.ArchiveVolume;
import com.csams.entity.ArchiveFile;
import com.csams.service.ArchiveVolumeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 案卷管理控制器
 */
@Tag(name = "案卷管理", description = "案卷CRUD操作")
@RestController
@RequestMapping("/api/archiveVolume")
@RequiredArgsConstructor
public class ArchiveVolumeController {

    private final ArchiveVolumeService archiveVolumeService;

    @Operation(summary = "分页查询案卷列表")
    @GetMapping("/page")
    public Result<Page<ArchiveVolume>> page(@RequestParam(defaultValue = "1") Long current,
                                            @RequestParam(defaultValue = "10") Long size,
                                            @RequestParam(required = false) String volumeNo,
                                            @RequestParam(required = false) String volumeTitle,
                                            @RequestParam(required = false) Long typeId,
                                            @RequestParam(required = false) Integer status) {
        Page<ArchiveVolume> page = archiveVolumeService.page(current, size, volumeNo, 
                                                            volumeTitle, typeId, status);
        return Result.success(page);
    }

    @Operation(summary = "根据ID查询案卷")
    @GetMapping("/{id}")
    public Result<ArchiveVolume> getById(@PathVariable Long id) {
        ArchiveVolume volume = archiveVolumeService.getById(id);
        return Result.success(volume);
    }

    @Operation(summary = "创建案卷")
    @PostMapping
    public Result<ArchiveVolume> create(@RequestBody ArchiveVolume volume) {
        ArchiveVolume created = archiveVolumeService.createVolume(volume);
        return Result.success(created);
    }

    @Operation(summary = "更新案卷")
    @PutMapping
    public Result<Void> update(@RequestBody ArchiveVolume volume) {
        archiveVolumeService.updateVolume(volume);
        return Result.success();
    }

    @Operation(summary = "删除案卷")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        archiveVolumeService.deleteVolume(id);
        return Result.success();
    }

    @Operation(summary = "提交案卷")
    @PostMapping("/{id}/submit")
    public Result<Void> submit(@PathVariable Long id) {
        archiveVolumeService.submitVolume(id);
        return Result.success();
    }

    @Operation(summary = "生成卷号")
    @GetMapping("/generateVolumeNo")
    public Result<String> generateVolumeNo(@RequestParam String year) {
        String volumeNo = archiveVolumeService.generateVolumeNo(year);
        return Result.success(volumeNo);
    }

    @Operation(summary = "获取案卷文件列表")
    @GetMapping("/{id}/files")
    public Result<List<ArchiveFile>> getFiles(@PathVariable Long id) {
        List<ArchiveFile> files = archiveVolumeService.getFilesByVolumeId(id);
        return Result.success(files);
    }

    @Operation(summary = "更新文件顺序")
    @PutMapping("/{id}/fileOrder")
    public Result<Void> updateFileOrder(@PathVariable Long id, @RequestBody List<Long> fileIds) {
        archiveVolumeService.updateFileOrder(id, fileIds);
        return Result.success();
    }

    @Operation(summary = "完成档案整理")
    @PutMapping("/{id}/completeOrganization")
    public Result<Void> completeOrganization(@PathVariable Long id) {
        archiveVolumeService.completeOrganization(id);
        return Result.success();
    }
}
