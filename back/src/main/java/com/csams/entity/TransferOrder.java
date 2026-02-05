package com.csams.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
 * 移交单实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("transfer_order")
@Schema(description = "移交单实体")
public class TransferOrder extends BaseEntity {

    @TableId(type = IdType.AUTO)
    @Schema(description = "移交单ID")
    private Long id;

    @Schema(description = "移交单号")
    private String transferNo;

    @Schema(description = "移交单位")
    private String transferUnit;

    @Schema(description = "接收单位")
    private String receiveUnit;

    @Schema(description = "移交人ID")
    private Long transferUserId;

    @Schema(description = "接收人ID")
    private Long receiveUserId;

    @Schema(description = "移交日期")
    private LocalDate transferDate;

    @Schema(description = "案卷数量")
    private Integer volumeCount;

    @Schema(description = "文件数量")
    private Integer fileCount;

    @Schema(description = "状态(0待审核 1审核通过 2审核拒绝)")
    private Integer status;

    @Schema(description = "审核意见")
    private String auditRemark;

    @Schema(description = "审核人ID")
    private Long auditUserId;

    @Schema(description = "审核时间")
    private LocalDate auditTime;

    @Schema(description = "备注")
    private String remark;
}
