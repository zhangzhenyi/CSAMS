package com.csams.controller;

import com.csams.common.Result;
import com.csams.dto.LoginDTO;
import com.csams.service.AuthService;
import com.csams.vo.LoginVO;
import com.csams.vo.MenuVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 认证控制器
 */
@Tag(name = "认证管理", description = "用户登录、登出、获取用户信息等接口")
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "用户登录")
    @PostMapping("/login")
    public Result<LoginVO> login(@RequestBody LoginDTO loginDTO) {
        LoginVO loginVO = authService.login(loginDTO);
        return Result.success(loginVO);
    }

    @Operation(summary = "用户登出")
    @PostMapping("/logout")
    public Result<Void> logout(HttpServletRequest request) {
        String token = extractToken(request);
        authService.logout(token);
        return Result.success();
    }

    @Operation(summary = "获取当前用户信息")
    @GetMapping("/currentUser")
    public Result<LoginVO> getCurrentUser(HttpServletRequest request) {
        String token = extractToken(request);
        LoginVO loginVO = authService.getCurrentUser(token);
        return Result.success(loginVO);
    }

    @Operation(summary = "获取用户菜单树")
    @GetMapping("/menu")
    public Result<List<MenuVO>> getUserMenuTree(HttpServletRequest request) {
        String token = extractToken(request);
        Long userId = extractUserIdFromToken(token);
        List<MenuVO> menuTree = authService.getUserMenuTree(userId);
        return Result.success(menuTree);
    }

    /**
     * 从请求头中提取Token
     */
    private String extractToken(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }

    /**
     * 从Token中提取用户ID(简化版本,实际应该在拦截器中处理)
     */
    private Long extractUserIdFromToken(String token) {
        // TODO: 实际应该在Security上下文中获取
        // 这里为了演示简化处理
        return 1L;
    }
}
