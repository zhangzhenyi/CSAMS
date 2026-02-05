package com.csams.service;

import com.csams.dto.LoginDTO;
import com.csams.vo.LoginVO;
import com.csams.vo.MenuVO;

import java.util.List;

/**
 * 认证服务接口
 */
public interface AuthService {

    /**
     * 用户登录
     */
    LoginVO login(LoginDTO loginDTO);

    /**
     * 用户登出
     */
    void logout(String token);

    /**
     * 获取当前登录用户信息
     */
    LoginVO getCurrentUser(String token);

    /**
     * 获取用户菜单树
     */
    List<MenuVO> getUserMenuTree(Long userId);
}
