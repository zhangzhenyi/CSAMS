package com.csams.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.csams.entity.ArchiveVolume;
import com.csams.entity.ArchiveFile;
import com.csams.mapper.ArchiveVolumeMapper;
import com.csams.mapper.ArchiveFileMapper;
import com.csams.service.ArchiveVolumeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

/**
 * 案卷服务实现类
 */
@Service
public class ArchiveVolumeServiceImpl extends ServiceImpl<ArchiveVolumeMapper, ArchiveVolume> 
    implements ArchiveVolumeService {

    @Autowired
    private ArchiveFileMapper archiveFileMapper;

    @Override
    public Page<ArchiveVolume> page(Long current, Long size, String volumeNo, 
                                    String volumeTitle, Long typeId, Integer status) {
        Page<ArchiveVolume> page = new Page<>(current, size);
        return baseMapper.selectVolumePage(page, volumeNo, volumeTitle, typeId, status);
    }

    @Override
    public ArchiveVolume createVolume(ArchiveVolume volume) {
        // 生成案卷号
        if (volume.getVolumeNo() == null || volume.getVolumeNo().isEmpty()) {
            String year = volume.getYear() != null ? volume.getYear() : String.valueOf(java.time.LocalDate.now().getYear());
            volume.setVolumeNo(generateVolumeNo(year));
        }
        this.save(volume);
        return volume;
    }

    @Override
    public boolean updateVolume(ArchiveVolume volume) {
        return this.updateById(volume);
    }

    @Override
    public boolean deleteVolume(Long id) {
        // 检查案卷下是否有文件
        List<ArchiveFile> files = archiveFileMapper.selectByVolumeId(id);
        if (!files.isEmpty()) {
            throw new RuntimeException("案卷下存在文件，无法删除");
        }
        return this.removeById(id);
    }

    @Override
    public boolean submitVolume(Long id) {
        ArchiveVolume volume = this.getById(id);
        if (volume == null) {
            throw new RuntimeException("案卷不存在");
        }
        volume.setStatus(1); // 已整理
        return this.updateById(volume);
    }

    @Override
    public String generateVolumeNo(String year) {
        // 生成格式: VOL-年份-序号
        // 查询当前年份的最大序号
        Integer maxSeq = baseMapper.selectMaxSeqByYear(year);
        int seq = (maxSeq == null ? 0 : maxSeq) + 1;
        return String.format("VOL-%s-%04d", year, seq);
    }

    @Override
    public List<ArchiveFile> getFilesByVolumeId(Long volumeId) {
        return archiveFileMapper.selectByVolumeId(volumeId);
    }

    @Override
    @Transactional
    public boolean updateFileOrder(Long volumeId, List<Long> fileIds) {
        // 检查案卷是否存在
        if (this.getById(volumeId) == null) {
            throw new RuntimeException("案卷不存在");
        }
        
        // 更新文件顺序
        // 注意：由于ArchiveFile实体类中没有sort字段，这里暂时只验证文件归属
        for (Long fileId : fileIds) {
            ArchiveFile file = archiveFileMapper.selectById(fileId);
            if (file == null || !file.getVolumeId().equals(volumeId)) {
                throw new RuntimeException("文件不存在或不属于该案卷");
            }
        }
        return true;
    }

    @Override
    public boolean completeOrganization(Long volumeId) {
        ArchiveVolume volume = this.getById(volumeId);
        if (volume == null) {
            throw new RuntimeException("案卷不存在");
        }
        volume.setStatus(1); // 已整理
        return this.updateById(volume);
    }

    /**
     * 生成案卷号（兼容旧方法）
     */
    private String generateVolumeNo() {
        String year = String.valueOf(java.time.LocalDate.now().getYear());
        return generateVolumeNo(year);
    }
}
