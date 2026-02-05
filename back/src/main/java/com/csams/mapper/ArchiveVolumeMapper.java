package com.csams.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csams.entity.ArchiveVolume;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 案卷Mapper
 */
@Mapper
public interface ArchiveVolumeMapper extends BaseMapper<ArchiveVolume> {

    /**
     * 分页查询案卷列表
     */
    Page<ArchiveVolume> selectVolumePage(Page<ArchiveVolume> page,
                                        @Param("volumeNo") String volumeNo,
                                        @Param("volumeTitle") String volumeTitle,
                                        @Param("typeId") Long typeId,
                                        @Param("status") Integer status);
    
    /**
     * 查询指定年份的最大序号
     */
    Integer selectMaxSeqByYear(@Param("year") String year);
}
