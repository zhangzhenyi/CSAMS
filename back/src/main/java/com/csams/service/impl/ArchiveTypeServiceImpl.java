package com.csams.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.csams.entity.ArchiveType;
import com.csams.mapper.ArchiveTypeMapper;
import com.csams.service.ArchiveTypeService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 * 档案类型服务实现类
 */
@Service
public class ArchiveTypeServiceImpl extends ServiceImpl<ArchiveTypeMapper, ArchiveType> implements ArchiveTypeService {

    @Override
    public Page<ArchiveType> page(Long current, Long size, String typeName) {
        Page<ArchiveType> page = new Page<>(current, size);
        LambdaQueryWrapper<ArchiveType> queryWrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.isNotBlank(typeName)) {
            queryWrapper.like(ArchiveType::getTypeName, typeName);
        }
        
        queryWrapper.orderByAsc(ArchiveType::getSortOrder);
        return this.page(page, queryWrapper);
    }
}
