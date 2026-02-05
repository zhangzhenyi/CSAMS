package com.csams.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.csams.common.ErrorCode;
import com.csams.dto.LoginDTO;
import com.csams.dto.LoginUserDTO;
import com.csams.entity.SysMenu;
import com.csams.entity.SysRole;
import com.csams.entity.SysRoleMenu;
import com.csams.entity.SysUser;
import com.csams.entity.SysUserRole;
import com.csams.exception.BusinessException;
import com.csams.mapper.SysMenuMapper;
import com.csams.mapper.SysRoleMapper;
import com.csams.mapper.SysRoleMenuMapper;
import com.csams.mapper.SysUserMapper;
import com.csams.mapper.SysUserRoleMapper;
import com.csams.service.AuthService;
import com.csams.util.JwtUtil;
import com.csams.vo.LoginVO;
import com.csams.vo.MenuVO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AuthServiceImplTest {

    @InjectMocks
    private AuthServiceImpl authService;

    @Mock
    private SysUserMapper sysUserMapper;

    @Mock
    private SysRoleMapper sysRoleMapper;

    @Mock
    private SysMenuMapper sysMenuMapper;

    @Mock
    private SysUserRoleMapper sysUserRoleMapper;

    @Mock
    private SysRoleMenuMapper sysRoleMenuMapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtUtil jwtUtil;

    private LoginDTO loginDTO;
    private SysUser user;
    private List<SysUserRole> userRoles;
    private List<SysRole> roles;
    private List<SysRoleMenu> roleMenus;
    private List<SysMenu> menus;

    @BeforeEach
    void setUp() {
        // 初始化测试数据
        loginDTO = new LoginDTO();
        loginDTO.setUsername("admin");
        loginDTO.setPassword("Admin@123");

        user = new SysUser();
        user.setId(1L);
        user.setFondsId(1L);
        user.setUserName("admin");
        user.setRealName("系统管理员");
        user.setPassword("$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH");
        user.setStatus(1);

        userRoles = new ArrayList<>();
        SysUserRole userRole = new SysUserRole();
        userRole.setUserId(1L);
        userRole.setRoleId(1L);
        userRoles.add(userRole);

        roles = new ArrayList<>();
        SysRole role = new SysRole();
        role.setId(1L);
        role.setRoleCode("ADMIN");
        role.setRoleName("管理员");
        roles.add(role);

        roleMenus = new ArrayList<>();
        SysRoleMenu roleMenu = new SysRoleMenu();
        roleMenu.setRoleId(1L);
        roleMenu.setMenuId(1L);
        roleMenus.add(roleMenu);

        menus = new ArrayList<>();
        SysMenu menu = new SysMenu();
        menu.setId(1L);
        menu.setMenuName("测试菜单");
        menu.setParentId(0L);
        menu.setMenuType(1);
        menu.setPath("/test");
        menu.setComponent("TestComponent");
        menu.setIcon("test-icon");
        menu.setSortOrder(1);
        menu.setPermission("test:permission");
        menus.add(menu);
    }

    @Test
    void testLogin_Success() {
        // 模拟服务调用
        when(sysUserMapper.selectOne(any(LambdaQueryWrapper.class))).thenReturn(user);
        when(passwordEncoder.matches(anyString(), anyString())).thenReturn(true);
        when(jwtUtil.generateToken(anyLong(), anyString())).thenReturn("test-token");

        // 执行测试
        LoginVO result = authService.login(loginDTO);

        // 验证结果
        assertNotNull(result);
        assertEquals("test-token", result.getToken());
        assertNotNull(result.getUserInfo());
        assertEquals("admin", result.getUserInfo().getUsername());
        assertEquals("系统管理员", result.getUserInfo().getRealName());
    }

    @Test
    void testLogin_UserNotFound() {
        // 模拟服务调用
        when(sysUserMapper.selectOne(any(LambdaQueryWrapper.class))).thenReturn(null);

        // 执行测试并验证异常
        BusinessException exception = assertThrows(BusinessException.class, () -> authService.login(loginDTO));
        assertEquals(ErrorCode.USER_NOT_EXIST.getCode(), exception.getCode());
    }

    @Test
    void testLogin_PasswordError() {
        // 模拟服务调用
        when(sysUserMapper.selectOne(any(LambdaQueryWrapper.class))).thenReturn(user);
        when(passwordEncoder.matches(anyString(), anyString())).thenReturn(false);

        // 执行测试并验证异常
        BusinessException exception = assertThrows(BusinessException.class, () -> authService.login(loginDTO));
        assertEquals(ErrorCode.PASSWORD_ERROR.getCode(), exception.getCode());
    }

    @Test
    void testLogin_UserDisabled() {
        // 修改用户状态为禁用
        user.setStatus(0);

        // 模拟服务调用
        when(sysUserMapper.selectOne(any(LambdaQueryWrapper.class))).thenReturn(user);
        when(passwordEncoder.matches(anyString(), anyString())).thenReturn(true);

        // 执行测试并验证异常
        BusinessException exception = assertThrows(BusinessException.class, () -> authService.login(loginDTO));
        assertEquals(ErrorCode.USER_DISABLED.getCode(), exception.getCode());
    }

    @Test
    void testLogout() {
        // 执行测试
        authService.logout("test-token");
        // 由于logout方法目前是空实现，所以这里只需要确认方法能正常执行
    }

    @Test
    void testGetCurrentUser_Success() {
        // 模拟服务调用
        when(jwtUtil.getUserIdFromToken(anyString())).thenReturn(1L);
        when(sysUserMapper.selectById(anyLong())).thenReturn(user);
        when(sysUserRoleMapper.selectList(any(LambdaQueryWrapper.class))).thenReturn(userRoles);
        when(sysRoleMapper.selectBatchIds(anyList())).thenReturn(roles);
        when(sysRoleMenuMapper.selectList(any(LambdaQueryWrapper.class))).thenReturn(roleMenus);
        when(sysMenuMapper.selectBatchIds(anyList())).thenReturn(menus);

        // 执行测试
        LoginVO result = authService.getCurrentUser("test-token");

        // 验证结果
        assertNotNull(result);
        assertEquals("test-token", result.getToken());
        assertNotNull(result.getUserInfo());
    }

    @Test
    void testGetCurrentUser_TokenInvalid() {
        // 模拟服务调用
        when(jwtUtil.getUserIdFromToken(anyString())).thenReturn(null);

        // 执行测试并验证异常
        BusinessException exception = assertThrows(BusinessException.class, () -> authService.getCurrentUser("test-token"));
        assertEquals(ErrorCode.TOKEN_INVALID.getCode(), exception.getCode());
    }

    @Test
    void testGetUserMenuTree_WithMenus() {
        // 模拟服务调用
        when(sysUserRoleMapper.selectList(any(LambdaQueryWrapper.class))).thenReturn(userRoles);
        when(sysRoleMenuMapper.selectList(any(LambdaQueryWrapper.class))).thenReturn(roleMenus);
        when(sysMenuMapper.selectList(any(LambdaQueryWrapper.class))).thenReturn(menus);

        // 执行测试
        List<MenuVO> result = authService.getUserMenuTree(1L);

        // 验证结果
        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
        assertEquals("测试菜单", result.get(0).getMenuName());
    }

    @Test
    void testGetUserMenuTree_NoRoles() {
        // 模拟服务调用
        when(sysUserRoleMapper.selectList(any(LambdaQueryWrapper.class))).thenReturn(new ArrayList<>());

        // 执行测试
        List<MenuVO> result = authService.getUserMenuTree(1L);

        // 验证结果
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void testGetUserMenuTree_NoMenus() {
        // 模拟服务调用
        when(sysUserRoleMapper.selectList(any(LambdaQueryWrapper.class))).thenReturn(userRoles);
        when(sysRoleMenuMapper.selectList(any(LambdaQueryWrapper.class))).thenReturn(new ArrayList<>());

        // 执行测试
        List<MenuVO> result = authService.getUserMenuTree(1L);

        // 验证结果
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}
