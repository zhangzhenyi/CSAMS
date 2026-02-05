package com.csams.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.csams.entity.ArchiveType;

/**
 * 档案类型服务接口
 */
public interface ArchiveTypeService extends IService<ArchiveType> {

    /**
     * 分页查询档案类型列表
     */
    Page<ArchiveType> page(Long current, Long size, String typeName);
}
