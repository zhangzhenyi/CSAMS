package com.csams.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.csams.entity.SysMenu;
import com.csams.mapper.SysMenuMapper;
import com.csams.mapper.SysRoleMenuMapper;
import com.csams.service.impl.SysMenuServiceImpl;
import com.csams.vo.MenuVO;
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
class SysMenuServiceTest {

    @Mock
    private SysMenuMapper sysMenuMapper;

    @Mock
    private SysRoleMenuMapper sysRoleMenuMapper;

    @InjectMocks
    private SysMenuServiceImpl sysMenuService;

    private SysMenu menu1;
    private SysMenu menu2;
    private SysMenu menu3;
    private SysMenu menu4;

    @BeforeEach
    void setUp() {
        // 创建测试数据
        menu1 = new SysMenu();
        menu1.setId(1L);
        menu1.setMenuName("系统管理");
        menu1.setPath("/system");
        menu1.setIcon("Setting");
        menu1.setParentId(0L);
        menu1.setSortOrder(1);
        menu1.setStatus(1);

        menu2 = new SysMenu();
        menu2.setId(2L);
        menu2.setMenuName("用户管理");
        menu2.setPath("/system/user");
        menu2.setIcon("User");
        menu2.setParentId(1L);
        menu2.setSortOrder(1);
        menu2.setStatus(1);

        menu3 = new SysMenu();
        menu3.setId(3L);
        menu3.setMenuName("角色管理");
        menu3.setPath("/system/role");
        menu3.setIcon("UserFilled");
        menu3.setParentId(1L);
        menu3.setSortOrder(2);
        menu3.setStatus(1);

        menu4 = new SysMenu();
        menu4.setId(4L);
        menu4.setMenuName("档案管理");
        menu4.setPath("/archive");
        menu4.setIcon("Document");
        menu4.setParentId(0L);
        menu4.setSortOrder(2);
        menu4.setStatus(1);
    }

    @Test
    void getMenuTree_shouldReturnTreeStructure() {
        // Arrange
        List<SysMenu> allMenus = Arrays.asList(menu1, menu2, menu3, menu4);
        when(sysMenuMapper.selectList(any(LambdaQueryWrapper.class)))
                .thenReturn(allMenus);

        // Act
        List<MenuVO> result = sysMenuService.getMenuTree();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size()); // 2个顶级菜单：系统管理、档案管理
        
        // 验证系统管理菜单
        MenuVO systemMenu = result.get(0);
        assertEquals("系统管理", systemMenu.getMenuName());
        assertEquals("/system", systemMenu.getPath());
        assertEquals(2, systemMenu.getChildren().size()); // 用户管理、角色管理
        
        // 验证子菜单
        MenuVO userMenu = systemMenu.getChildren().get(0);
        assertEquals("用户管理", userMenu.getMenuName());
        assertEquals("/system/user", userMenu.getPath());
        assertTrue(userMenu.getChildren().isEmpty());
        
        MenuVO roleMenu = systemMenu.getChildren().get(1);
        assertEquals("角色管理", roleMenu.getMenuName());
        assertEquals("/system/role", roleMenu.getPath());
        assertTrue(roleMenu.getChildren().isEmpty());
        
        // 验证档案管理菜单
        MenuVO archiveMenu = result.get(1);
        assertEquals("档案管理", archiveMenu.getMenuName());
        assertEquals("/archive", archiveMenu.getPath());
        assertTrue(archiveMenu.getChildren().isEmpty());
    }

    @Test
    void getMenuTree_shouldHandleEmptyList() {
        // Arrange
        List<SysMenu> emptyList = Arrays.asList();
        when(sysMenuMapper.selectList(any(LambdaQueryWrapper.class)))
                .thenReturn(emptyList);

        // Act
        List<MenuVO> result = sysMenuService.getMenuTree();

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void listByParentId_shouldReturnChildrenMenus() {
        // Arrange
        List<SysMenu> children = Arrays.asList(menu2, menu3);
        when(sysMenuMapper.selectList(any(LambdaQueryWrapper.class)))
                .thenReturn(children);

        // Act
        List<SysMenu> result = sysMenuService.listByParentId(1L);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("用户管理", result.get(0).getMenuName());
        assertEquals("角色管理", result.get(1).getMenuName());
    }

    @Test
    void listByParentId_shouldReturnEmptyWhenNoChildren() {
        // Arrange
        List<SysMenu> emptyList = Arrays.asList();
        when(sysMenuMapper.selectList(any(LambdaQueryWrapper.class)))
                .thenReturn(emptyList);

        // Act
        List<SysMenu> result = sysMenuService.listByParentId(999L);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void listByRoleId_shouldReturnRoleMenus() {
        // Arrange
        List<SysMenu> roleMenus = Arrays.asList(menu1, menu2);
        when(sysMenuMapper.selectMenusByRoleId(1L))
                .thenReturn(roleMenus);

        // Act
        List<SysMenu> result = sysMenuService.listByRoleId(1L);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("系统管理", result.get(0).getMenuName());
        assertEquals("用户管理", result.get(1).getMenuName());
    }

    @Test
    void getMenuTreeByUserId_shouldReturnUserMenuTree() {
        // Arrange
        List<SysMenu> userMenus = Arrays.asList(menu1, menu2, menu3);
        when(sysMenuMapper.selectMenusByUserId(1L))
                .thenReturn(userMenus);

        // Act
        List<MenuVO> result = sysMenuService.getMenuTreeByUserId(1L);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size()); // 只有系统管理一个顶级菜单
        MenuVO systemMenu = result.get(0);
        assertEquals("系统管理", systemMenu.getMenuName());
        assertEquals(2, systemMenu.getChildren().size()); // 用户管理、角色管理
    }

    @Test
    void listAll_shouldReturnAllMenusSorted() {
        // Arrange
        List<SysMenu> allMenus = Arrays.asList(menu1, menu4, menu2, menu3);
        when(sysMenuMapper.selectList(any(LambdaQueryWrapper.class)))
                .thenReturn(allMenus);

        // Act
        List<SysMenu> result = sysMenuService.listAll();

        // Assert
        assertNotNull(result);
        assertEquals(4, result.size());
        // 验证顺序
        assertEquals("系统管理", result.get(0).getMenuName());
        assertEquals("档案管理", result.get(1).getMenuName());
        assertEquals("用户管理", result.get(2).getMenuName());
        assertEquals("角色管理", result.get(3).getMenuName());
    }

    @Test
    void checkPathExists_shouldReturnTrueWhenPathExists() {
        // Arrange
        when(sysMenuMapper.selectCount(any(LambdaQueryWrapper.class)))
                .thenReturn(1L);

        // Act
        boolean result = sysMenuService.checkPathExists("/system/user");

        // Assert
        assertTrue(result);
    }

    @Test
    void checkPathExists_shouldReturnFalseWhenPathNotExists() {
        // Arrange
        when(sysMenuMapper.selectCount(any(LambdaQueryWrapper.class)))
                .thenReturn(0L);

        // Act
        boolean result = sysMenuService.checkPathExists("/not/exists");

        // Assert
        assertFalse(result);
    }

    @Test
    void buildMenuTree_shouldBuildCorrectTree() {
        // Arrange
        List<SysMenu> menus = Arrays.asList(menu1, menu2, menu3, menu4);

        // Act
        List<MenuVO> result = sysMenuService.getMenuTree();

        // 由于 getMenuTree() 会调用私有方法 buildMenuTree，我们需要通过公共方法测试
        // 这里我们直接验证 getMenuTree() 的结果
        when(sysMenuMapper.selectList(any(LambdaQueryWrapper.class)))
                .thenReturn(menus);

        result = sysMenuService.getMenuTree();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        
        // 验证树结构正确
        MenuVO systemMenu = findMenuByName(result, "系统管理");
        assertNotNull(systemMenu);
        assertEquals(2, systemMenu.getChildren().size());
        
        MenuVO archiveMenu = findMenuByName(result, "档案管理");
        assertNotNull(archiveMenu);
        assertTrue(archiveMenu.getChildren().isEmpty());
    }

    private MenuVO findMenuByName(List<MenuVO> menus, String name) {
        for (MenuVO menu : menus) {
            if (name.equals(menu.getMenuName())) {
                return menu;
            }
        }
        return null;
    }
}