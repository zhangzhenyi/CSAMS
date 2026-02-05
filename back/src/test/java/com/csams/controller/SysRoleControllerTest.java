package com.csams.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csams.entity.SysRole;
import com.csams.service.SysRoleService;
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

@WebMvcTest(SysRoleController.class)
@WithMockUser
class SysRoleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private SysRoleService sysRoleService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void page_ShouldReturnRolePage() throws Exception {
        // Arrange
        Page<SysRole> page = new Page<>();
        SysRole role = new SysRole();
        role.setId(1L);
        role.setRoleName("管理员");
        role.setRoleCode("ADMIN");
        page.setRecords(Arrays.asList(role));
        page.setTotal(1);
        
        when(sysRoleService.page(anyLong(), anyLong(), any())).thenReturn(page);

        // Act & Assert
        mockMvc.perform(get("/api/role/page")
                .param("current", "1")
                .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.records[0].roleName").value("管理员"));
    }

    @Test
    void getById_ShouldReturnRole() throws Exception {
        // Arrange
        SysRole role = new SysRole();
        role.setId(1L);
        role.setRoleName("管理员");
        when(sysRoleService.getById(1L)).thenReturn(role);

        // Act & Assert
        mockMvc.perform(get("/api/role/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.roleName").value("管理员"));
    }

    @Test
    void list_ShouldReturnAllRoles() throws Exception {
        // Arrange
        SysRole role1 = new SysRole();
        role1.setId(1L);
        role1.setRoleName("管理员");
        SysRole role2 = new SysRole();
        role2.setId(2L);
        role2.setRoleName("用户");
        when(sysRoleService.listAll()).thenReturn(Arrays.asList(role1, role2));

        // Act & Assert
        mockMvc.perform(get("/api/role/list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data.length()").value(2));
    }

    @Test
    void add_ShouldCreateRole() throws Exception {
        // Arrange
        SysRole role = new SysRole();
        role.setRoleName("测试角色");
        role.setRoleCode("TEST");
        when(sysRoleService.save(any(SysRole.class))).thenReturn(true);

        // Act & Assert
        mockMvc.perform(post("/api/role")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(role)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void update_ShouldUpdateRole() throws Exception {
        // Arrange
        SysRole role = new SysRole();
        role.setId(1L);
        role.setRoleName("更新角色");
        when(sysRoleService.updateById(any(SysRole.class))).thenReturn(true);

        // Act & Assert
        mockMvc.perform(put("/api/role")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(role)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void delete_ShouldRemoveRole() throws Exception {
        // Arrange
        when(sysRoleService.removeById(1L)).thenReturn(true);

        // Act & Assert
        mockMvc.perform(delete("/api/role/1").with(csrf()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void assignMenus_ShouldAssignMenusToRole() throws Exception {
        // Arrange
        List<Long> menuIds = Arrays.asList(1L, 2L, 3L);
        doNothing().when(sysRoleService).assignMenus(eq(1L), anyList());

        // Act & Assert
        mockMvc.perform(post("/api/role/1/menus")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(menuIds)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void getRoleMenuIds_ShouldReturnMenuIds() throws Exception {
        // Arrange
        when(sysRoleService.getRoleMenuIds(1L)).thenReturn(Arrays.asList(1L, 2L, 3L));

        // Act & Assert
        mockMvc.perform(get("/api/role/1/menus"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data.length()").value(3));
    }
}
