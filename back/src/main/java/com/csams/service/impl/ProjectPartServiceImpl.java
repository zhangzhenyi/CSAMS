package com.csams.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.csams.entity.ArchiveFile;
import com.csams.entity.ArchiveVolume;
import com.csams.mapper.ArchiveFileMapper;
import com.csams.mapper.ArchiveVolumeMapper;
import com.csams.service.ProjectPartService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 工程部位服务实现类
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ProjectPartServiceImpl implements ProjectPartService {

    private final ArchiveVolumeMapper volumeMapper;
    private final ArchiveFileMapper fileMapper;

    @Override
    public List<Map<String, Object>> getProjectPartTree(Long projectId) {
        log.info("获取工程部位树, projectId: {}", projectId);
        
        // TODO: 从数据库查询实际的工程部位数据
        // 当前版本返回模拟数据
        List<Map<String, Object>> tree = new ArrayList<>();
        
        // 标段
        Map<String, Object> section1 = createTreeNode("1", "一标段", "section");
        section1.put("children", new ArrayList<>());
        
        // 单位工程
        Map<String, Object> unit1 = createTreeNode("1-1", "1号楼", "unit");
        List<Map<String, Object>> unitChildren = new ArrayList<>();
        
        // 分部工程
        Map<String, Object> division1 = createTreeNode("1-1-1", "地基与基础", "division");
        List<Map<String, Object>> divisionChildren = new ArrayList<>();
        
        // 分项工程
        Map<String, Object> item1 = createTreeNode("1-1-1-1", "土方工程", "item");
        List<Map<String, Object>> itemChildren = new ArrayList<>();
        
        // 检验批
        Map<String, Object> batch1 = createTreeNode("1-1-1-1-1", "土方开挖检验批", "batch");
        itemChildren.add(batch1);
        
        Map<String, Object> batch2 = createTreeNode("1-1-1-1-2", "土方回填检验批", "batch");
        itemChildren.add(batch2);
        
        item1.put("children", itemChildren);
        divisionChildren.add(item1);
        
        division1.put("children", divisionChildren);
        unitChildren.add(division1);
        
        unit1.put("children", unitChildren);
        ((List<Map<String, Object>>) section1.get("children")).add(unit1);
        
        tree.add(section1);
        
        return tree;
    }

    @Override
    public List<ArchiveFile> getArchivesByPart(Long projectId, String section, 
                                                String unitProject, String divisionProject, 
                                                String itemProject) {
        log.info("根据工程部位查询档案, projectId: {}, section: {}, unitProject: {}", 
                projectId, section, unitProject);
        
        // 查询案卷
        LambdaQueryWrapper<ArchiveVolume> volumeWrapper = new LambdaQueryWrapper<>();
        volumeWrapper.eq(ArchiveVolume::getProjectId, projectId);
        
        if (section != null && !section.isEmpty()) {
            volumeWrapper.eq(ArchiveVolume::getSection, section);
        }
        if (unitProject != null && !unitProject.isEmpty()) {
            volumeWrapper.eq(ArchiveVolume::getUnitProject, unitProject);
        }
        if (divisionProject != null && !divisionProject.isEmpty()) {
            volumeWrapper.eq(ArchiveVolume::getDivisionProject, divisionProject);
        }
        if (itemProject != null && !itemProject.isEmpty()) {
            volumeWrapper.eq(ArchiveVolume::getItemProject, itemProject);
        }
        
        List<ArchiveVolume> volumes = volumeMapper.selectList(volumeWrapper);
        
        // 查询案卷下的文件
        if (volumes.isEmpty()) {
            return new ArrayList<>();
        }
        
        List<Long> volumeIds = volumes.stream()
                .map(ArchiveVolume::getId)
                .toList();
        
        LambdaQueryWrapper<ArchiveFile> fileWrapper = new LambdaQueryWrapper<>();
        fileWrapper.in(ArchiveFile::getVolumeId, volumeIds);
        
        return fileMapper.selectList(fileWrapper);
    }

    @Override
    public List<ArchiveFile> traceByQualityIssue(String issueId, String keywords) {
        log.info("质量问题追溯, issueId: {}, keywords: {}", issueId, keywords);
        
        // TODO: 根据质量问题关联表查询相关档案
        // 当前版本通过关键词搜索文件标题
        LambdaQueryWrapper<ArchiveFile> wrapper = new LambdaQueryWrapper<>();
        
        if (keywords != null && !keywords.isEmpty()) {
            wrapper.like(ArchiveFile::getFileTitle, keywords);
        }
        
        return fileMapper.selectList(wrapper);
    }

    @Override
    public List<Map<String, Object>> getTimeline(Long projectId) {
        log.info("获取时间轴, projectId: {}", projectId);
        
        // TODO: 从数据库查询实际的工程节点数据
        // 当前版本返回模拟数据
        List<Map<String, Object>> timeline = new ArrayList<>();
        
        Map<String, Object> event1 = new HashMap<>();
        event1.put("date", "2026-01-10");
        event1.put("title", "土方开挖完成");
        event1.put("description", "1号楼土方开挖完成");
        event1.put("archiveCount", 5);
        timeline.add(event1);
        
        Map<String, Object> event2 = new HashMap<>();
        event2.put("date", "2026-01-15");
        event2.put("title", "基础验槽");
        event2.put("description", "1号楼基础验槽通过");
        event2.put("archiveCount", 3);
        timeline.add(event2);
        
        Map<String, Object> event3 = new HashMap<>();
        event3.put("date", "2026-01-20");
        event3.put("title", "混凝土浇筑");
        event3.put("description", "1号楼基础混凝土浇筑完成");
        event3.put("archiveCount", 8);
        timeline.add(event3);
        
        Map<String, Object> event4 = new HashMap<>();
        event4.put("date", "2026-01-25");
        event4.put("title", "质量检测");
        event4.put("description", "基础工程质量检测完成");
        event4.put("archiveCount", 6);
        timeline.add(event4);
        
        return timeline;
    }

    /**
     * 创建树节点
     */
    private Map<String, Object> createTreeNode(String id, String name, String type) {
        Map<String, Object> node = new HashMap<>();
        node.put("id", id);
        node.put("name", name);
        node.put("type", type);
        node.put("children", new ArrayList<>());
        return node;
    }
}
