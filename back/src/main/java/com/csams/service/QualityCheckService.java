package com.csams.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.csams.entity.QualityCheck;

/**
 * 四性检测服务接口
 */
public interface QualityCheckService extends IService<QualityCheck> {

    /**
     * 真实性检测
     * 验证电子签名和文件哈希值
     */
    boolean checkAuthenticity(Long fileId);

    /**
     * 完整性检测
     * 验证文件是否完整无损
     */
    boolean checkIntegrity(Long fileId);

    /**
     * 可用性检测
     * 检测文件格式是否可用
     */
    boolean checkUsability(Long fileId);

    /**
     * 安全性检测
     * 检测文件是否包含病毒或恶意代码
     */
    boolean checkSecurity(Long fileId);

    /**
     * 执行全部四性检测
     */
    boolean checkAll(Long fileId);
}
