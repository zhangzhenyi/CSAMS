package com.csams.controller;

import com.csams.common.Result;
import com.csams.dto.LoginDTO;
import com.csams.filter.JwtAuthenticationFilter;
import com.csams.mapper.SysMenuMapper;
import com.csams.mapper.SysRoleMapper;
import com.csams.mapper.SysRoleMenuMapper;
import com.csams.mapper.SysUserMapper;
import com.csams.mapper.SysUserRoleMapper;
import com.csams.service.AuthService;
import com.csams.util.JwtUtil;
import com.csams.vo.LoginVO;
import com.csams.vo.MenuVO;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false)
@ExtendWith(MockitoExtension.class)
public class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthService authService;
    
    @MockBean
    private JwtUtil jwtUtil;
    
    @MockBean
    private PasswordEncoder passwordEncoder;
    
    @MockBean
    private SysUserMapper sysUserMapper;
    
    @MockBean
    private SysRoleMapper sysRoleMapper;
    
    @MockBean
    private SysMenuMapper sysMenuMapper;
    
    @MockBean
    private SysUserRoleMapper sysUserRoleMapper;
    
    @MockBean
    private SysRoleMenuMapper sysRoleMenuMapper;
    
    @MockBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    private LoginVO loginVO;
    private List<MenuVO> menuTree;

    @BeforeEach
    void setUp() {
        // 初始化测试数据
        loginVO = new LoginVO();
        loginVO.setToken("test-token");
        
        menuTree = new ArrayList<>();
        MenuVO menu = new MenuVO();
        menu.setId(1L);
        menu.setMenuName("测试菜单");
        menu.setParentId(0L);
        menu.setMenuType(1);
        menu.setPath("/test");
        menu.setComponent("TestComponent");
        menu.setIcon("test-icon");
        menu.setSortOrder(1);
        menu.setPermission("test:permission");
        menuTree.add(menu);
        
        // 设置JwtUtil的mock行为
        when(jwtUtil.validateToken(anyString())).thenReturn(true);
        when(jwtUtil.getUserIdFromToken(anyString())).thenReturn(1L);
        when(jwtUtil.getUsernameFromToken(anyString())).thenReturn("admin");
    }

    @Test
    void testLogin() throws Exception {
        // 模拟服务调用
        when(authService.login(any(LoginDTO.class))).thenReturn(loginVO);

        // 执行测试
        mockMvc.perform(MockMvcRequestBuilders.post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"username\": \"admin\", \"password\": \"Admin@123\"}")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.code").value(200))
                .andExpect(MockMvcResultMatchers.jsonPath("$.data.token").value("test-token"));
    }

    @Test
    void testLogout() throws Exception {
        // 执行测试
        mockMvc.perform(MockMvcRequestBuilders.post("/api/auth/logout")
                .header("Authorization", "Bearer test-token")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.code").value(200));
    }

    @Test
    void testGetCurrentUser() throws Exception {
        // 模拟服务调用
        when(authService.getCurrentUser(anyString())).thenReturn(loginVO);

        // 执行测试
        mockMvc.perform(MockMvcRequestBuilders.get("/api/auth/currentUser")
                .header("Authorization", "Bearer test-token")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.code").value(200))
                .andExpect(MockMvcResultMatchers.jsonPath("$.data.token").value("test-token"));
    }

    @Test
    void testGetUserMenuTree() throws Exception {
        // 模拟服务调用
        when(authService.getUserMenuTree(anyLong())).thenReturn(menuTree);

        // 执行测试
        mockMvc.perform(MockMvcRequestBuilders.get("/api/auth/menu")
                .header("Authorization", "Bearer test-token")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.code").value(200))
                .andExpect(MockMvcResultMatchers.jsonPath("$.data[0].menuName").value("测试菜单"));
    }
}
