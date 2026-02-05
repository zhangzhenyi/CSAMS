package com.csams.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csams.entity.SysUser;
import com.csams.entity.SysUserRole;
import com.csams.mapper.SysUserMapper;
import com.csams.mapper.SysUserRoleMapper;
import com.csams.service.impl.SysUserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SysUserServiceTest {

    @Mock
    private SysUserMapper sysUserMapper;

    @Mock
    private SysUserRoleMapper sysUserRoleMapper;

    @InjectMocks
    private SysUserServiceImpl sysUserService;

    private SysUser user1;
    private SysUser user2;
    private SysUserRole userRole1;
    private SysUserRole userRole2;

    @BeforeEach
    void setUp() {
        user1 = new SysUser();
        user1.setId(1L);
        user1.setUserName("admin");
        user1.setPassword("encodedPassword1");
        user1.setRealName("系统管理员");
        user1.setEmail("admin@example.com");
        user1.setPhone("13800138000");
        user1.setStatus(1);
        user1.setDeptId(1L);

        user2 = new SysUser();
        user2.setId(2L);
        user2.setUserName("user1");
        user2.setPassword("encodedPassword2");
        user2.setRealName("普通用户");
        user2.setEmail("user1@example.com");
        user2.setPhone("13800138001");
        user2.setStatus(1);
        user2.setDeptId(2L);

        userRole1 = new SysUserRole();
        userRole1.setId(1L);
        userRole1.setUserId(1L);
        userRole1.setRoleId(1L);

        userRole2 = new SysUserRole();
        userRole2.setId(2L);
        userRole2.setUserId(1L);
        userRole2.setRoleId(2L);
    }

    @Test
    void getByUserName_shouldReturnUser() {
        // Arrange
        when(sysUserMapper.selectOne(any(LambdaQueryWrapper.class)))
                .thenReturn(user1);

        // Act
        SysUser result = sysUserService.getByUserName("admin");

        // Assert
        assertNotNull(result);
        assertEquals("admin", result.getUserName());
        assertEquals("系统管理员", result.getRealName());
    }

    @Test
    void getByUserName_shouldReturnNullWhenNotFound() {
        // Arrange
        when(sysUserMapper.selectOne(any(LambdaQueryWrapper.class)))
                .thenReturn(null);

        // Act
        SysUser result = sysUserService.getByUserName("notfound");

        // Assert
        assertNull(result);
    }

    @Test
    void getByPhone_shouldReturnUser() {
        // Arrange
        when(sysUserMapper.selectOne(any(LambdaQueryWrapper.class)))
                .thenReturn(user1);

        // Act
        SysUser result = sysUserService.getByPhone("13800138000");

        // Assert
        assertNotNull(result);
        assertEquals("admin", result.getUserName());
        assertEquals("13800138000", result.getPhone());
    }

    @Test
    void getByPhone_shouldReturnNullWhenNotFound() {
        // Arrange
        when(sysUserMapper.selectOne(any(LambdaQueryWrapper.class)))
                .thenReturn(null);

        // Act
        SysUser result = sysUserService.getByPhone("99999999999");

        // Assert
        assertNull(result);
    }

    @Test
    void page_shouldReturnUserPageWithoutFilter() {
        // Arrange
        Page<SysUser> expectedPage = new Page<>(1, 10);
        expectedPage.setRecords(Arrays.asList(user1, user2));
        expectedPage.setTotal(2);

        when(sysUserMapper.selectPage(any(Page.class), any(LambdaQueryWrapper.class)))
                .thenReturn(expectedPage);

        // Act
        Page<SysUser> result = sysUserService.page(1L, 10L, null, null);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.getRecords().size());
        assertEquals("admin", result.getRecords().get(0).getUserName());
        assertEquals("user1", result.getRecords().get(1).getUserName());
        assertEquals(2, result.getTotal());
    }

    @Test
    void page_shouldFilterByUserName() {
        // Arrange
        Page<SysUser> expectedPage = new Page<>(1, 10);
        expectedPage.setRecords(Arrays.asList(user1));
        expectedPage.setTotal(1);

        when(sysUserMapper.selectPage(any(Page.class), any(LambdaQueryWrapper.class)))
                .thenReturn(expectedPage);

        // Act
        Page<SysUser> result = sysUserService.page(1L, 10L, "admin", null);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getRecords().size());
        assertEquals("admin", result.getRecords().get(0).getUserName());
    }

    @Test
    void page_shouldFilterByRealName() {
        // Arrange
        Page<SysUser> expectedPage = new Page<>(1, 10);
        expectedPage.setRecords(Arrays.asList(user1));
        expectedPage.setTotal(1);

        when(sysUserMapper.selectPage(any(Page.class), any(LambdaQueryWrapper.class)))
                .thenReturn(expectedPage);

        // Act
        Page<SysUser> result = sysUserService.page(1L, 10L, null, "系统管理员");

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getRecords().size());
        assertEquals("系统管理员", result.getRecords().get(0).getRealName());
    }

    @Test
    void page_shouldFilterByBothUserNameAndRealName() {
        // Arrange
        Page<SysUser> expectedPage = new Page<>(1, 10);
        expectedPage.setRecords(Arrays.asList(user1));
        expectedPage.setTotal(1);

        when(sysUserMapper.selectPage(any(Page.class), any(LambdaQueryWrapper.class)))
                .thenReturn(expectedPage);

        // Act
        Page<SysUser> result = sysUserService.page(1L, 10L, "admin", "系统管理员");

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getRecords().size());
        assertEquals("admin", result.getRecords().get(0).getUserName());
        assertEquals("系统管理员", result.getRecords().get(0).getRealName());
    }

    @Test
    void saveUser_shouldSaveNewUser() {
        // Arrange
        SysUser newUser = new SysUser();
        newUser.setUserName("newuser");
        newUser.setRealName("新用户");
        
        when(sysUserMapper.selectOne(any(LambdaQueryWrapper.class)))
                .thenReturn(null); // 用户名不存在
        when(sysUserMapper.insert(newUser)).thenReturn(1);

        // Act
        boolean result = sysUserService.saveUser(newUser);

        // Assert
        assertTrue(result);
    }

    @Test
    void saveUser_shouldReturnFalseWhenUsernameExists() {
        // Arrange
        SysUser newUser = new SysUser();
        newUser.setUserName("admin");
        
        when(sysUserMapper.selectOne(any(LambdaQueryWrapper.class)))
                .thenReturn(user1); // 用户名已存在

        // Act
        boolean result = sysUserService.saveUser(newUser);

        // Assert
        assertFalse(result);
        verify(sysUserMapper, never()).insert(any(SysUser.class));
    }

    @Test
    void updateUser_shouldUpdateUser() {
        // Arrange
        SysUser updatedUser = new SysUser();
        updatedUser.setId(1L);
        updatedUser.setUserName("admin");
        updatedUser.setRealName("更新后的管理员");
        
        when(sysUserMapper.selectOne(any(LambdaQueryWrapper.class)))
                .thenReturn(user1); // 用户名存在，但是同一个用户
        when(sysUserMapper.updateById(updatedUser)).thenReturn(1);

        // Act
        boolean result = sysUserService.updateUser(updatedUser);

        // Assert
        assertTrue(result);
    }

    @Test
    void updateUser_shouldReturnFalseWhenUsernameConflict() {
        // Arrange
        SysUser updatedUser = new SysUser();
        updatedUser.setId(2L); // 不同的用户ID
        updatedUser.setUserName("admin"); // 尝试使用已存在的用户名
        
        when(sysUserMapper.selectOne(any(LambdaQueryWrapper.class)))
                .thenReturn(user1); // 用户名已存在，且属于其他用户

        // Act
        boolean result = sysUserService.updateUser(updatedUser);

        // Assert
        assertFalse(result);
        verify(sysUserMapper, never()).updateById(any(SysUser.class));
    }

    @Test
    void updateUser_shouldUpdateWhenUsernameNotChanged() {
        // Arrange
        // user1的用户名是"admin"，我们更新同一个用户
        user1.setRealName("更新后的名称");
        
        when(sysUserMapper.selectOne(any(LambdaQueryWrapper.class)))
                .thenReturn(user1); // 返回同一个用户
        when(sysUserMapper.updateById(user1)).thenReturn(1);

        // Act
        boolean result = sysUserService.updateUser(user1);

        // Assert
        assertTrue(result);
    }

    @Test
    void assignRoles_shouldDeleteOldAndInsertNew() {
        // Arrange
        List<Long> roleIds = Arrays.asList(1L, 2L, 3L);
        
        when(sysUserRoleMapper.delete(any(LambdaQueryWrapper.class)))
                .thenReturn(2);
        
        // Act
        sysUserService.assignRoles(1L, roleIds);

        // Assert
        verify(sysUserRoleMapper, times(1)).delete(any(LambdaQueryWrapper.class));
        verify(sysUserRoleMapper, times(3)).insert(any(SysUserRole.class));
    }

    @Test
    void assignRoles_shouldDeleteOnlyWhenNoNewRoles() {
        // Arrange
        List<Long> roleIds = Arrays.asList();
        
        // Act
        sysUserService.assignRoles(1L, roleIds);

        // Assert
        verify(sysUserRoleMapper, times(1)).delete(any(LambdaQueryWrapper.class));
        verify(sysUserRoleMapper, never()).insert(any(SysUserRole.class));
    }

    @Test
    void assignRoles_shouldHandleNullRoleIds() {
        // Arrange
        List<Long> roleIds = null;
        
        // Act
        sysUserService.assignRoles(1L, roleIds);

        // Assert
        verify(sysUserRoleMapper, times(1)).delete(any(LambdaQueryWrapper.class));
        verify(sysUserRoleMapper, never()).insert(any(SysUserRole.class));
    }

    @Test
    void getUserRoleIds_shouldReturnRoleIds() {
        // Arrange
        List<SysUserRole> userRoles = Arrays.asList(userRole1, userRole2);
        when(sysUserRoleMapper.selectList(any(LambdaQueryWrapper.class)))
                .thenReturn(userRoles);

        // Act
        List<Long> result = sysUserService.getUserRoleIds(1L);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(1L, result.get(0));
        assertEquals(2L, result.get(1));
    }

    @Test
    void getUserRoleIds_shouldReturnEmptyListWhenNoRoles() {
        // Arrange
        List<SysUserRole> userRoles = Arrays.asList();
        when(sysUserRoleMapper.selectList(any(LambdaQueryWrapper.class)))
                .thenReturn(userRoles);

        // Act
        List<Long> result = sysUserService.getUserRoleIds(1L);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}