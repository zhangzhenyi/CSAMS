package com.csams.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 档案类型实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("archive_type")
@Schema(description = "档案类型实体")
public class ArchiveType extends BaseEntity {

    @TableId(type = IdType.AUTO)
    @Schema(description = "档案类型ID")
    private Long id;

    @Schema(description = "类型名称")
    private String typeName;

    @Schema(description = "类型编码")
    private String typeCode;

    @Schema(description = "类型描述")
    private String description;

    @Schema(description = "图标")
    private String icon;

    @Schema(description = "排序")
    private Integer sortOrder;

    @Schema(description = "状态(0正常 1禁用)")
    private Integer status;
}
