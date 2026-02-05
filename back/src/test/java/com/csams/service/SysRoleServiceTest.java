package com.csams.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csams.entity.SysRole;
import com.csams.entity.SysRoleMenu;
import com.csams.mapper.SysRoleMapper;
import com.csams.mapper.SysRoleMenuMapper;
import com.csams.service.impl.SysRoleServiceImpl;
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
class SysRoleServiceTest {

    @Mock
    private SysRoleMapper sysRoleMapper;

    @Mock
    private SysRoleMenuMapper sysRoleMenuMapper;

    @InjectMocks
    private SysRoleServiceImpl sysRoleService;

    private SysRole role1;
    private SysRole role2;
    private SysRoleMenu roleMenu1;
    private SysRoleMenu roleMenu2;

    @BeforeEach
    void setUp() {
        role1 = new SysRole();
        role1.setId(1L);
        role1.setRoleCode("admin");
        role1.setRoleName("系统管理员");
        role1.setSortOrder(1);
        role1.setStatus(0);

        role2 = new SysRole();
        role2.setId(2L);
        role2.setRoleCode("user");
        role2.setRoleName("普通用户");
        role2.setSortOrder(2);
        role2.setStatus(0);

        roleMenu1 = new SysRoleMenu();
        roleMenu1.setId(1L);
        roleMenu1.setRoleId(1L);
        roleMenu1.setMenuId(1L);

        roleMenu2 = new SysRoleMenu();
        roleMenu2.setId(2L);
        roleMenu2.setRoleId(1L);
        roleMenu2.setMenuId(2L);
    }

    @Test
    void page_shouldReturnRolePageWithoutFilter() {
        // Arrange
        Page<SysRole> expectedPage = new Page<>(1, 10);
        expectedPage.setRecords(Arrays.asList(role1, role2));
        expectedPage.setTotal(2);

        when(sysRoleMapper.selectPage(any(Page.class), any(LambdaQueryWrapper.class)))
                .thenReturn(expectedPage);

        // Act
        Page<SysRole> result = sysRoleService.page(1L, 10L, null);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.getRecords().size());
        assertEquals("admin", result.getRecords().get(0).getRoleCode());
        assertEquals("user", result.getRecords().get(1).getRoleCode());
    }

    @Test
    void page_shouldFilterByRoleName() {
        // Arrange
        Page<SysRole> expectedPage = new Page<>(1, 10);
        expectedPage.setRecords(Arrays.asList(role1));
        expectedPage.setTotal(1);

        when(sysRoleMapper.selectPage(any(Page.class), any(LambdaQueryWrapper.class)))
                .thenReturn(expectedPage);

        // Act
        Page<SysRole> result = sysRoleService.page(1L, 10L, "管理员");

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getRecords().size());
        assertEquals("admin", result.getRecords().get(0).getRoleCode());
    }

    @Test
    void listAll_shouldReturnAllActiveRoles() {
        // Arrange
        List<SysRole> expectedRoles = Arrays.asList(role1, role2);
        when(sysRoleMapper.selectList(any(LambdaQueryWrapper.class)))
                .thenReturn(expectedRoles);

        // Act
        List<SysRole> result = sysRoleService.listAll();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("admin", result.get(0).getRoleCode());
        assertEquals("user", result.get(1).getRoleCode());
    }

    @Test
    void getByRoleCode_shouldReturnRole() {
        // Arrange
        when(sysRoleMapper.selectOne(any(LambdaQueryWrapper.class)))
                .thenReturn(role1);

        // Act
        SysRole result = sysRoleService.getByRoleCode("admin");

        // Assert
        assertNotNull(result);
        assertEquals("admin", result.getRoleCode());
        assertEquals("系统管理员", result.getRoleName());
    }

    @Test
    void getByRoleCode_shouldReturnNullWhenNotFound() {
        // Arrange
        when(sysRoleMapper.selectOne(any(LambdaQueryWrapper.class)))
                .thenReturn(null);

        // Act
        SysRole result = sysRoleService.getByRoleCode("notfound");

        // Assert
        assertNull(result);
    }

    @Test
    void getRolesByUserId_shouldReturnRoles() {
        // Arrange
        List<SysRole> expectedRoles = Arrays.asList(role1);
        when(sysRoleMapper.selectRolesByUserId(1L))
                .thenReturn(expectedRoles);

        // Act
        List<SysRole> result = sysRoleService.getRolesByUserId(1L);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("admin", result.get(0).getRoleCode());
    }

    @Test
    void assignMenus_shouldDeleteOldAndInsertNew() {
        // Arrange
        List<Long> menuIds = Arrays.asList(1L, 2L, 3L);
        
        when(sysRoleMenuMapper.delete(any(LambdaQueryWrapper.class)))
                .thenReturn(3);
        
        // Act
        sysRoleService.assignMenus(1L, menuIds);

        // Assert
        verify(sysRoleMenuMapper, times(1)).delete(any(LambdaQueryWrapper.class));
        verify(sysRoleMenuMapper, times(3)).insert(any(SysRoleMenu.class));
    }

    @Test
    void assignMenus_shouldDeleteOnlyWhenNoNewMenus() {
        // Arrange
        List<Long> menuIds = Arrays.asList();
        
        // Act
        sysRoleService.assignMenus(1L, menuIds);

        // Assert
        verify(sysRoleMenuMapper, times(1)).delete(any(LambdaQueryWrapper.class));
        verify(sysRoleMenuMapper, never()).insert(any(SysRoleMenu.class));
    }

    @Test
    void assignMenus_shouldHandleNullMenuIds() {
        // Arrange
        List<Long> menuIds = null;
        
        // Act
        sysRoleService.assignMenus(1L, menuIds);

        // Assert
        verify(sysRoleMenuMapper, times(1)).delete(any(LambdaQueryWrapper.class));
        verify(sysRoleMenuMapper, never()).insert(any(SysRoleMenu.class));
    }

    @Test
    void getRoleMenuIds_shouldReturnMenuIds() {
        // Arrange
        List<SysRoleMenu> roleMenus = Arrays.asList(roleMenu1, roleMenu2);
        when(sysRoleMenuMapper.selectList(any(LambdaQueryWrapper.class)))
                .thenReturn(roleMenus);

        // Act
        List<Long> result = sysRoleService.getRoleMenuIds(1L);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(1L, result.get(0));
        assertEquals(2L, result.get(1));
    }

    @Test
    void getRoleMenuIds_shouldReturnEmptyListWhenNoMenus() {
        // Arrange
        List<SysRoleMenu> roleMenus = Arrays.asList();
        when(sysRoleMenuMapper.selectList(any(LambdaQueryWrapper.class)))
                .thenReturn(roleMenus);

        // Act
        List<Long> result = sysRoleService.getRoleMenuIds(1L);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}