package com.csams.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csams.common.Result;
import com.csams.entity.QualityCheck;
import com.csams.service.QualityCheckService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 四性检测控制器
 */
@Tag(name = "四性检测", description = "档案四性检测接口")
@RestController
@RequestMapping("/api/qualityCheck")
@RequiredArgsConstructor
public class QualityCheckController {

    private final QualityCheckService qualityCheckService;

    @Operation(summary = "真实性检测")
    @PostMapping("/authenticity")
    public Result<Boolean> checkAuthenticity(@RequestBody Long fileId) {
        boolean result = qualityCheckService.checkAuthenticity(fileId);
        return Result.success(result);
    }

    @Operation(summary = "完整性检测")
    @PostMapping("/integrity")
    public Result<Boolean> checkIntegrity(@RequestBody Long fileId) {
        boolean result = qualityCheckService.checkIntegrity(fileId);
        return Result.success(result);
    }

    @Operation(summary = "可用性检测")
    @PostMapping("/usability")
    public Result<Boolean> checkUsability(@RequestBody Long fileId) {
        boolean result = qualityCheckService.checkUsability(fileId);
        return Result.success(result);
    }

    @Operation(summary = "安全性检测")
    @PostMapping("/security")
    public Result<Boolean> checkSecurity(@RequestBody Long fileId) {
        boolean result = qualityCheckService.checkSecurity(fileId);
        return Result.success(result);
    }

    @Operation(summary = "执行全部四性检测")
    @PostMapping("/checkAll")
    public Result<Boolean> checkAll(@RequestBody Long fileId) {
        boolean result = qualityCheckService.checkAll(fileId);
        return Result.success(result);
    }

    @Operation(summary = "查询检测记录")
    @GetMapping("/history/{fileId}")
    public Result<Page<QualityCheck>> getHistory(@PathVariable Long fileId,
                                                 @RequestParam(defaultValue = "1") Long current,
                                                 @RequestParam(defaultValue = "10") Long size) {
        Page<QualityCheck> page = new Page<>(current, size);
        LambdaQueryWrapper<QualityCheck> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(QualityCheck::getFileId, fileId)
                   .orderByDesc(QualityCheck::getCheckTime);
        return Result.success(qualityCheckService.page(page, queryWrapper));
    }

    @Operation(summary = "获取检测报告")
    @GetMapping("/report/{checkId}")
    public Result<QualityCheck> getReport(@PathVariable Long checkId) {
        QualityCheck check = qualityCheckService.getById(checkId);
        return Result.success(check);
    }
}
