package com.csams.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
 * 案卷文件实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("archive_file")
@Schema(description = "案卷文件实体")
public class ArchiveFile extends BaseEntity {

    @TableId(type = IdType.AUTO)
    @Schema(description = "文件ID")
    private Long id;

    @Schema(description = "案卷ID")
    private Long volumeId;

    @Schema(description = "文件编号")
    private String fileNo;

    @Schema(description = "文件标题")
    private String fileTitle;

    @Schema(description = "责任者")
    private String responsible;

    @Schema(description = "文件日期")
    private LocalDate fileDate;

    @Schema(description = "页号")
    private String pageNo;

    @Schema(description = "页数")
    private Integer pageCount;

    @Schema(description = "文件类型(0原生电子文件 1扫描文件)")
    private Integer fileType;

    @Schema(description = "文件格式")
    private String fileFormat;

    @Schema(description = "文件大小(字节)")
    private Long fileSize;

    @Schema(description = "文件路径")
    private String filePath;

    @Schema(description = "文件哈希值(MD5)")
    private String fileHash;

    @Schema(description = "电子签名标识")
    private String signature;

    @Schema(description = "归档日期")
    private LocalDate archiveDate;

    @Schema(description = "状态(0待整理 1已整理 2已移交 3已归档)")
    private Integer status;

    @Schema(description = "备注")
    private String remark;
}
