package com.csams.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.csams.entity.ArchiveFile;

import java.util.List;
import java.util.Map;

/**
 * 工程部位服务接口
 */
public interface ProjectPartService {

    /**
     * 获取工程部位树
     * 标段 -> 单位工程 -> 分部工程 -> 分项工程 -> 检验批
     */
    List<Map<String, Object>> getProjectPartTree(Long projectId);

    /**
     * 根据工程部位查询档案
     */
    List<ArchiveFile> getArchivesByPart(Long projectId, String section, 
                                         String unitProject, String divisionProject, 
                                         String itemProject);

    /**
     * 质量问题追溯
     * 根据问题ID或关键词查找相关档案
     */
    List<ArchiveFile> traceByQualityIssue(String issueId, String keywords);

    /**
     * 时间轴追溯
     * 获取工程节点的时间线和相关档案
     */
    List<Map<String, Object>> getTimeline(Long projectId);
}
