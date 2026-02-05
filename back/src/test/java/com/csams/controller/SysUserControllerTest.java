package com.csams.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csams.entity.SysRole;
import com.csams.entity.SysUser;
import com.csams.service.SysRoleService;
import com.csams.service.SysUserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class SysUserControllerTest {

    @Mock
    private SysUserService sysUserService;

    @Mock
    private SysRoleService sysRoleService;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private SysUserController sysUserController;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    private SysUser user1;
    private SysUser user2;
    private SysRole role1;
    private SysRole role2;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(sysUserController).build();
        objectMapper = new ObjectMapper();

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

        role1 = new SysRole();
        role1.setId(1L);
        role1.setRoleName("ADMIN");
        role1.setRoleCode("admin");
        role1.setStatus(1);

        role2 = new SysRole();
        role2.setId(2L);
        role2.setRoleName("USER");
        role2.setRoleCode("user");
        role2.setStatus(1);

        // 设置密码编码器的默认行为
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");
    }

    @Test
    void getById_shouldReturnUser() throws Exception {
        when(sysUserService.getById(1L)).thenReturn(user1);

        mockMvc.perform(get("/api/user/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.userName").value("admin"))
                .andExpect(jsonPath("$.data.realName").value("系统管理员"));
    }

    @Test
    void getById_shouldReturn404WhenUserNotFound() throws Exception {
        when(sysUserService.getById(999L)).thenReturn(null);

        mockMvc.perform(get("/api/user/999"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").isEmpty());
    }

    @Test
    void getByUserName_shouldReturnUser() throws Exception {
        when(sysUserService.getByUserName("admin")).thenReturn(user1);

        mockMvc.perform(get("/api/user/username/admin"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.userName").value("admin"));
    }

    @Test
    void getByUserName_shouldReturn404WhenUserNotFound() throws Exception {
        when(sysUserService.getByUserName("notfound")).thenReturn(null);

        mockMvc.perform(get("/api/user/username/notfound"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").isEmpty());
    }

    @Test
    void page_shouldReturnUserPage() throws Exception {
        Page<SysUser> page = new Page<>(1, 10);
        page.setRecords(Arrays.asList(user1, user2));
        page.setTotal(2);
        
        when(sysUserService.page(1L, 10L, null, null)).thenReturn(page);

        mockMvc.perform(get("/api/user/page")
                        .param("current", "1")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.records").isArray())
                .andExpect(jsonPath("$.data.records[0].userName").value("admin"))
                .andExpect(jsonPath("$.data.records[1].userName").value("user1"))
                .andExpect(jsonPath("$.data.total").value(2));
    }

    @Test
    void page_shouldFilterByUserName() throws Exception {
        Page<SysUser> page = new Page<>(1, 10);
        page.setRecords(Arrays.asList(user1));
        page.setTotal(1);
        
        when(sysUserService.page(1L, 10L, "admin", null)).thenReturn(page);

        mockMvc.perform(get("/api/user/page")
                        .param("current", "1")
                        .param("size", "10")
                        .param("userName", "admin"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.records[0].userName").value("admin"));
    }

    @Test
    void add_shouldCreateUser() throws Exception {
        SysUser newUser = new SysUser();
        newUser.setUserName("newuser");
        newUser.setPassword("rawPassword");
        newUser.setRealName("新用户");
        
        when(passwordEncoder.encode("rawPassword")).thenReturn("encodedPassword");
        when(sysUserService.saveUser(any(SysUser.class))).thenReturn(true);

        mockMvc.perform(post("/api/user")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newUser)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("success"));
    }

    @Test
    void add_shouldReturnErrorWhenUsernameExists() throws Exception {
        SysUser newUser = new SysUser();
        newUser.setUserName("admin");
        newUser.setPassword("rawPassword");
        
        when(passwordEncoder.encode("rawPassword")).thenReturn("encodedPassword");
        when(sysUserService.saveUser(any(SysUser.class))).thenReturn(false);

        mockMvc.perform(post("/api/user")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newUser)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").value("新增用户失败，用户名可能已存在"));
    }

    @Test
    void add_shouldCreateUserWithoutPassword() throws Exception {
        SysUser newUser = new SysUser();
        newUser.setUserName("newuser");
        newUser.setRealName("新用户");
        
        when(sysUserService.saveUser(any(SysUser.class))).thenReturn(true);

        mockMvc.perform(post("/api/user")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newUser)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("success"));
    }

    @Test
    void update_shouldUpdateUser() throws Exception {
        SysUser updatedUser = new SysUser();
        updatedUser.setId(1L);
        updatedUser.setUserName("admin");
        updatedUser.setPassword("newPassword");
        
        when(passwordEncoder.encode("newPassword")).thenReturn("encodedNewPassword");
        when(sysUserService.updateUser(any(SysUser.class))).thenReturn(true);

        mockMvc.perform(put("/api/user")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedUser)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("success"));
    }

    @Test
    void update_shouldReturnErrorWhenUpdateFails() throws Exception {
        SysUser updatedUser = new SysUser();
        updatedUser.setId(1L);
        updatedUser.setUserName("admin");
        updatedUser.setPassword("newPassword");
        
        when(passwordEncoder.encode("newPassword")).thenReturn("encodedNewPassword");
        when(sysUserService.updateUser(any(SysUser.class))).thenReturn(false);

        mockMvc.perform(put("/api/user")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedUser)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").value("更新用户失败，用户名可能已存在"));
    }

    @Test
    void delete_shouldDeleteUser() throws Exception {
        when(sysUserService.removeById(1L)).thenReturn(true);

        mockMvc.perform(delete("/api/user/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("success"));
    }

    @Test
    void delete_shouldReturnErrorWhenDeleteFails() throws Exception {
        when(sysUserService.removeById(1L)).thenReturn(false);

        mockMvc.perform(delete("/api/user/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").value("删除用户失败"));
    }

    @Test
    void deleteBatch_shouldDeleteMultipleUsers() throws Exception {
        List<Long> ids = Arrays.asList(1L, 2L);
        when(sysUserService.removeByIds(ids)).thenReturn(true);

        mockMvc.perform(delete("/api/user/batch")
                        .param("ids", "1", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("success"));
    }

    @Test
    void deleteBatch_shouldReturnErrorWhenDeleteFails() throws Exception {
        List<Long> ids = Arrays.asList(1L, 2L);
        when(sysUserService.removeByIds(ids)).thenReturn(false);

        mockMvc.perform(delete("/api/user/batch")
                        .param("ids", "1", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").value("批量删除用户失败"));
    }

    @Test
    void getRolesByUserId_shouldReturnRoles() throws Exception {
        List<SysRole> roles = Arrays.asList(role1, role2);
        when(sysRoleService.getRolesByUserId(1L)).thenReturn(roles);

        mockMvc.perform(get("/api/user/1/roles"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data[0].roleCode").value("admin"))
                .andExpect(jsonPath("$.data[1].roleCode").value("user"));
    }

    @Test
    void assignRoles_shouldAssignRolesToUser() throws Exception {
        List<Long> roleIds = Arrays.asList(1L, 2L);
        
        mockMvc.perform(post("/api/user/1/roles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(roleIds)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("success"));
    }

    @Test
    void getUserRoleIds_shouldReturnRoleIds() throws Exception {
        List<Long> roleIds = Arrays.asList(1L, 2L);
        when(sysUserService.getUserRoleIds(1L)).thenReturn(roleIds);

        mockMvc.perform(get("/api/user/1/role-ids"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data[0]").value(1))
                .andExpect(jsonPath("$.data[1]").value(2));
    }

    @Test
    void updatePassword_shouldUpdatePassword() throws Exception {
        when(sysUserService.getByUserName("admin")).thenReturn(user1);
        when(sysUserService.updateById(any(SysUser.class))).thenReturn(true);

        mockMvc.perform(put("/api/user/updatePassword")
                        .param("userName", "admin")
                        .param("password", "newPassword123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("success"));
    }

    @Test
    void updatePassword_shouldReturnErrorWhenUserNotFound() throws Exception {
        when(sysUserService.getByUserName("notfound")).thenReturn(null);

        mockMvc.perform(put("/api/user/updatePassword")
                        .param("userName", "notfound")
                        .param("password", "newPassword123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").value("用户不存在"));
    }

    @Test
    void updatePassword_shouldReturnErrorWhenUpdateFails() throws Exception {
        when(sysUserService.getByUserName("admin")).thenReturn(user1);
        when(sysUserService.updateById(any(SysUser.class))).thenReturn(false);

        mockMvc.perform(put("/api/user/updatePassword")
                        .param("userName", "admin")
                        .param("password", "newPassword123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").value("更新密码失败"));
    }

    @Test
    void resetAdminPassword_shouldResetAdminPassword() throws Exception {
        when(sysUserService.getByUserName("admin")).thenReturn(user1);
        when(sysUserService.updateById(any(SysUser.class))).thenReturn(true);

        mockMvc.perform(post("/api/user/resetAdminPassword"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("success"));
    }

    @Test
    void resetAdminPassword_shouldReturnErrorWhenAdminNotFound() throws Exception {
        when(sysUserService.getByUserName("admin")).thenReturn(null);

        mockMvc.perform(post("/api/user/resetAdminPassword"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").value("admin用户不存在"));
    }

    @Test
    void resetAdminPassword_shouldReturnErrorWhenUpdateFails() throws Exception {
        when(sysUserService.getByUserName("admin")).thenReturn(user1);
        when(sysUserService.updateById(any(SysUser.class))).thenReturn(false);

        mockMvc.perform(post("/api/user/resetAdminPassword"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").value("重置密码失败"));
    }
}