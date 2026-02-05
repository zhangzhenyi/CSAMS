package com.csams.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.csams.entity.ArchiveFile;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 案卷文件Mapper
 */
@Mapper
public interface ArchiveFileMapper extends BaseMapper<ArchiveFile> {
    /**
     * 根据案卷ID查询文件列表
     */
    List<ArchiveFile> selectByVolumeId(@Param("volumeId") Long volumeId);
}
