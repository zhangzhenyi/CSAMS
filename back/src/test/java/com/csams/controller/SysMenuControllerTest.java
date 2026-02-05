package com.csams.controller;

import com.csams.entity.SysMenu;
import com.csams.service.SysMenuService;
import com.csams.vo.MenuVO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(SysMenuController.class)
@WithMockUser
class SysMenuControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private SysMenuService sysMenuService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getMenuTree_ShouldReturnMenuTree() throws Exception {
        // Arrange
        MenuVO menu = new MenuVO();
        menu.setId(1L);
        menu.setMenuName("系统管理");
        when(sysMenuService.getMenuTree()).thenReturn(Arrays.asList(menu));

        // Act & Assert
        mockMvc.perform(get("/api/menu/tree"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data[0].menuName").value("系统管理"));
    }

    @Test
    void list_ShouldReturnAllMenus() throws Exception {
        // Arrange
        SysMenu menu1 = new SysMenu();
        menu1.setId(1L);
        menu1.setMenuName("用户管理");
        SysMenu menu2 = new SysMenu();
        menu2.setId(2L);
        menu2.setMenuName("角色管理");
        when(sysMenuService.listAll()).thenReturn(Arrays.asList(menu1, menu2));

        // Act & Assert
        mockMvc.perform(get("/api/menu/list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.length()").value(2));
    }

    @Test
    void getById_ShouldReturnMenu() throws Exception {
        // Arrange
        SysMenu menu = new SysMenu();
        menu.setId(1L);
        menu.setMenuName("用户管理");
        when(sysMenuService.getById(1L)).thenReturn(menu);

        // Act & Assert
        mockMvc.perform(get("/api/menu/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.menuName").value("用户管理"));
    }

    @Test
    void add_ShouldCreateMenu() throws Exception {
        // Arrange
        SysMenu menu = new SysMenu();
        menu.setMenuName("测试菜单");
        menu.setPath("/test");
        menu.setMenuType(1);
        when(sysMenuService.save(any(SysMenu.class))).thenReturn(true);

        // Act & Assert
        mockMvc.perform(post("/api/menu")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(menu)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void update_ShouldUpdateMenu() throws Exception {
        // Arrange
        SysMenu menu = new SysMenu();
        menu.setId(1L);
        menu.setMenuName("更新菜单");
        when(sysMenuService.updateById(any(SysMenu.class))).thenReturn(true);

        // Act & Assert
        mockMvc.perform(put("/api/menu")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(menu)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void delete_ShouldRemoveMenu() throws Exception {
        // Arrange
        when(sysMenuService.listByParentId(1L)).thenReturn(Arrays.asList());
        when(sysMenuService.removeById(1L)).thenReturn(true);

        // Act & Assert
        mockMvc.perform(delete("/api/menu/1").with(csrf()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void delete_ShouldReturnError_WhenMenuHasChildren() throws Exception {
        // Arrange
        SysMenu child = new SysMenu();
        child.setId(2L);
        when(sysMenuService.listByParentId(1L)).thenReturn(Arrays.asList(child));

        // Act & Assert
        mockMvc.perform(delete("/api/menu/1").with(csrf()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.msg").value("该菜单下有子菜单，请先删除子菜单"));
    }

    @Test
    void checkPathExists_ShouldReturnBoolean() throws Exception {
        // Arrange
        when(sysMenuService.checkPathExists("/test")).thenReturn(true);

        // Act & Assert
        mockMvc.perform(get("/api/menu/check-path").param("path", "/test"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").value(true));
    }
}
