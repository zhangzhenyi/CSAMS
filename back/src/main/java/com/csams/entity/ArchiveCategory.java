package com.csams.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 档案分类表实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("archive_category")
@Schema(description = "档案分类表实体")
public class ArchiveCategory extends BaseEntity {

    @TableId(type = IdType.AUTO)
    @Schema(description = "分类ID")
    private Long id;

    @Schema(description = "档案类型ID")
    private Long typeId;

    @Schema(description = "分类名称")
    private String categoryName;

    @Schema(description = "分类编码")
    private String categoryCode;

    @Schema(description = "父分类ID")
    private Long parentId;

    @Schema(description = "保留期限代码")
    private String retentionCode;

    @Schema(description = "密级代码")
    private String securityCode;

    @Schema(description = "排序")
    private Integer sortOrder;
}
