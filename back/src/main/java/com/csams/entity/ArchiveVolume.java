package com.csams.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
 * 案卷实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("archive_volume")
@Schema(description = "案卷实体")
public class ArchiveVolume extends BaseEntity {

    @TableId(type = IdType.AUTO)
    @Schema(description = "案卷ID")
    private Long id;

    @Schema(description = "案卷号")
    private String volumeNo;

    @Schema(description = "案卷标题")
    private String volumeTitle;

    @Schema(description = "年度")
    private String year;

    @Schema(description = "保管期限代码")
    private String retentionCode;

    @Schema(description = "密级代码")
    private String securityCode;

    @Schema(description = "档案类型ID")
    private Long typeId;

    @Schema(description = "归档目录ID")
    private Long catalogId;

    @Schema(description = "项目ID")
    private Long projectId;

    @Schema(description = "标段")
    private String section;

    @Schema(description = "单位工程")
    private String unitProject;

    @Schema(description = "分部工程")
    private String divisionProject;

    @Schema(description = "分项工程")
    private String itemProject;

    @Schema(description = "卷内文件数")
    private Integer fileCount;

    @Schema(description = "页数")
    private Integer pageCount;

    @Schema(description = "归档日期")
    private LocalDate archiveDate;

    @Schema(description = "状态(0待整理 1已整理 2已移交 3已归档)")
    private Integer status;

    @Schema(description = "备注")
    private String remark;
}
