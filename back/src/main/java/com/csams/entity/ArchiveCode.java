package com.csams.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 档案代码表实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("archive_code")
@Schema(description = "档案代码表实体")
public class ArchiveCode extends BaseEntity {

    @TableId(type = IdType.AUTO)
    @Schema(description = "代码ID")
    private Long id;

    @Schema(description = "代码类型(01全宗号 02门类代码 03保管期限 04密级 05档案门类)")
    private String codeType;

    @Schema(description = "代码")
    private String code;

    @Schema(description = "代码名称")
    private String codeName;

    @Schema(description = "说明")
    private String description;
}
