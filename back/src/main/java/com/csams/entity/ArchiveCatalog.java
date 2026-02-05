package com.csams.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 归档目录树实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("archive_catalog")
@Schema(description = "归档目录树实体")
public class ArchiveCatalog extends BaseEntity {

    @TableId(type = IdType.AUTO)
    @Schema(description = "目录ID")
    private Long id;

    @Schema(description = "目录名称")
    private String catalogName;

    @Schema(description = "目录编码(A~J)")
    private String catalogCode;

    @Schema(description = "父目录ID")
    private Long parentId;

    @Schema(description = "层级(1~3)")
    private Integer level;

    @Schema(description = "排序")
    private Integer sortOrder;
}
