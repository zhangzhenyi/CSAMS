package com.csams.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.csams.entity.ArchiveVolume;
import com.csams.entity.ArchiveFile;
import java.util.List;

/**
 * 案卷服务接口
 */
public interface ArchiveVolumeService extends IService<ArchiveVolume> {

    /**
     * 分页查询案卷列表
     */
    Page<ArchiveVolume> page(Long current, Long size, String volumeNo, 
                              String volumeTitle, Long typeId, Integer status);

    /**
     * 创建案卷
     */
    ArchiveVolume createVolume(ArchiveVolume volume);

    /**
     * 更新案卷
     */
    boolean updateVolume(ArchiveVolume volume);

    /**
     * 删除案卷
     */
    boolean deleteVolume(Long id);

    /**
     * 提交案卷
     */
    boolean submitVolume(Long id);

    /**
     * 生成卷号
     */
    String generateVolumeNo(String year);

    /**
     * 获取案卷文件列表
     */
    List<ArchiveFile> getFilesByVolumeId(Long volumeId);

    /**
     * 更新文件顺序
     */
    boolean updateFileOrder(Long volumeId, List<Long> fileIds);

    /**
     * 完成档案整理
     */
    boolean completeOrganization(Long volumeId);
}
