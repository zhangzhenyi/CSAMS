package com.csams.vo;

import com.csams.dto.LoginUserDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 登录响应VO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "登录响应VO")
public class LoginVO {

    @Schema(description = "访问令牌")
    private String token;

    @Schema(description = "用户信息")
    private LoginUserDTO userInfo;
}
