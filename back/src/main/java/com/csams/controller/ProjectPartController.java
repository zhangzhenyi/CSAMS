package com.csams.controller;

import com.csams.common.Result;
import com.csams.entity.ArchiveFile;
import com.csams.service.ProjectPartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 工程部位控制器
 */
@Tag(name = "质量追溯", description = "工程部位和质量追溯接口")
@RestController
@RequestMapping("/api/projectPart")
@RequiredArgsConstructor
public class ProjectPartController {

    private final ProjectPartService projectPartService;

    @Operation(summary = "获取工程部位树")
    @GetMapping("/tree/{projectId}")
    public Result<List<Map<String, Object>>> getProjectPartTree(@PathVariable Long projectId) {
        List<Map<String, Object>> tree = projectPartService.getProjectPartTree(projectId);
        return Result.success(tree);
    }

    @Operation(summary = "根据工程部位查询档案")
    @GetMapping("/archives")
    public Result<List<ArchiveFile>> getArchivesByPart(
            @RequestParam Long projectId,
            @RequestParam(required = false) String section,
            @RequestParam(required = false) String unitProject,
            @RequestParam(required = false) String divisionProject,
            @RequestParam(required = false) String itemProject) {
        List<ArchiveFile> files = projectPartService.getArchivesByPart(
                projectId, section, unitProject, divisionProject, itemProject);
        return Result.success(files);
    }

    @Operation(summary = "质量问题追溯")
    @GetMapping("/qualityIssue")
    public Result<List<ArchiveFile>> traceByQualityIssue(
            @RequestParam(required = false) String issueId,
            @RequestParam(required = false) String keywords) {
        List<ArchiveFile> files = projectPartService.traceByQualityIssue(issueId, keywords);
        return Result.success(files);
    }

    @Operation(summary = "获取时间轴")
    @GetMapping("/timeline/{projectId}")
    public Result<List<Map<String, Object>>> getTimeline(@PathVariable Long projectId) {
        List<Map<String, Object>> timeline = projectPartService.getTimeline(projectId);
        return Result.success(timeline);
    }
}
