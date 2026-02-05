package com.csams.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
 * 四性检测实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("quality_check")
@Schema(description = "四性检测实体")
public class QualityCheck extends BaseEntity {

    @TableId(type = IdType.AUTO)
    @Schema(description = "检测ID")
    private Long id;

    @Schema(description = "案卷ID")
    private Long volumeId;

    @Schema(description = "文件ID")
    private Long fileId;

    @Schema(description = "检测类型(1真实性 2完整性 3可用性 4安全性)")
    private Integer checkType;

    @Schema(description = "检测状态(0待检测 1检测中 2检测通过 3检测未通过)")
    private Integer checkStatus;

    @Schema(description = "检测结果详情(JSON格式)")
    private String checkResult;

    @Schema(description = "检测失败原因")
    private String failReason;

    @Schema(description = "检测人ID")
    private Long checkUserId;

    @Schema(description = "检测时间")
    private LocalDate checkTime;

    @Schema(description = "备注")
    private String remark;
}
