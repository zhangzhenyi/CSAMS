package com.csams.controller;

import com.csams.entity.SysDept;
import com.csams.service.SysDeptService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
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
class SysDeptControllerTest {

    @Mock
    private SysDeptService sysDeptService;

    @InjectMocks
    private SysDeptController sysDeptController;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    private SysDept dept1;
    private SysDept dept2;
    private SysDept childDept;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(sysDeptController).build();
        objectMapper = new ObjectMapper();

        dept1 = new SysDept();
        dept1.setId(1L);
        dept1.setDeptCode("D001");
        dept1.setDeptName("技术部");
        dept1.setParentId(0L);
        dept1.setSort(1);
        dept1.setStatus(1);

        dept2 = new SysDept();
        dept2.setId(2L);
        dept2.setDeptCode("D002");
        dept2.setDeptName("市场部");
        dept2.setParentId(0L);
        dept2.setSort(2);
        dept2.setStatus(1);

        childDept = new SysDept();
        childDept.setId(3L);
        childDept.setDeptCode("D001001");
        childDept.setDeptName("前端开发组");
        childDept.setParentId(1L);
        childDept.setSort(1);
        childDept.setStatus(1);
    }

    @Test
    void getDeptTree_shouldReturnDeptTree() throws Exception {
        List<SysDept> deptList = Arrays.asList(dept1, dept2);
        when(sysDeptService.getDeptTree()).thenReturn(deptList);

        mockMvc.perform(get("/api/dept/tree"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data[0].deptCode").value("D001"))
                .andExpect(jsonPath("$.data[1].deptCode").value("D002"));
    }

    @Test
    void list_shouldReturnAllDepts() throws Exception {
        List<SysDept> deptList = Arrays.asList(dept1, dept2);
        when(sysDeptService.listAll()).thenReturn(deptList);

        mockMvc.perform(get("/api/dept/list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data[0].deptCode").value("D001"))
                .andExpect(jsonPath("$.data[1].deptCode").value("D002"));
    }

    @Test
    void getById_shouldReturnDept() throws Exception {
        when(sysDeptService.getById(1L)).thenReturn(dept1);

        mockMvc.perform(get("/api/dept/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.deptCode").value("D001"))
                .andExpect(jsonPath("$.data.deptName").value("技术部"));
    }

    @Test
    void getById_shouldReturn404WhenDeptNotFound() throws Exception {
        when(sysDeptService.getById(999L)).thenReturn(null);

        mockMvc.perform(get("/api/dept/999"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").isEmpty());
    }

    @Test
    void getChildren_shouldReturnChildrenDepts() throws Exception {
        List<SysDept> children = Arrays.asList(childDept);
        when(sysDeptService.listByParentId(1L)).thenReturn(children);

        mockMvc.perform(get("/api/dept/children/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data[0].deptCode").value("D001001"));
    }

    @Test
    void getByDeptCode_shouldReturnDept() throws Exception {
        when(sysDeptService.getByDeptCode("D001")).thenReturn(dept1);

        mockMvc.perform(get("/api/dept/code/D001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.deptCode").value("D001"))
                .andExpect(jsonPath("$.data.deptName").value("技术部"));
    }

    @Test
    void add_shouldCreateDept() throws Exception {
        SysDept newDept = new SysDept();
        newDept.setDeptCode("D003");
        newDept.setDeptName("人事部");
        newDept.setParentId(0L);
        newDept.setSort(3);
        newDept.setStatus(1);

        when(sysDeptService.checkDeptCodeExists("D003")).thenReturn(false);
        when(sysDeptService.save(any(SysDept.class))).thenReturn(true);

        mockMvc.perform(post("/api/dept")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newDept)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("success"));
    }

    @Test
    void add_shouldReturnErrorWhenDeptCodeExists() throws Exception {
        SysDept newDept = new SysDept();
        newDept.setDeptCode("D001");
        newDept.setDeptName("技术部");

        when(sysDeptService.checkDeptCodeExists("D001")).thenReturn(true);

        mockMvc.perform(post("/api/dept")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newDept)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").value("部门编码已存在"));
    }

    @Test
    void update_shouldUpdateDept() throws Exception {
        when(sysDeptService.updateById(any(SysDept.class))).thenReturn(true);

        mockMvc.perform(put("/api/dept")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dept1)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("success"));
    }

    @Test
    void update_shouldReturnErrorWhenUpdateFails() throws Exception {
        when(sysDeptService.updateById(any(SysDept.class))).thenReturn(false);

        mockMvc.perform(put("/api/dept")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dept1)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").value("更新部门失败"));
    }

    @Test
    void delete_shouldDeleteDept() throws Exception {
        when(sysDeptService.hasChildren(1L)).thenReturn(false);
        when(sysDeptService.removeById(1L)).thenReturn(true);

        mockMvc.perform(delete("/api/dept/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("success"));
    }

    @Test
    void delete_shouldReturnErrorWhenHasChildren() throws Exception {
        when(sysDeptService.hasChildren(1L)).thenReturn(true);

        mockMvc.perform(delete("/api/dept/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").value("该部门下有子部门，请先删除子部门"));
    }

    @Test
    void delete_shouldReturnErrorWhenDeleteFails() throws Exception {
        when(sysDeptService.hasChildren(1L)).thenReturn(false);
        when(sysDeptService.removeById(1L)).thenReturn(false);

        mockMvc.perform(delete("/api/dept/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").value("删除部门失败"));
    }

    @Test
    void deleteBatch_shouldDeleteMultipleDepts() throws Exception {
        List<Long> ids = Arrays.asList(1L, 2L);
        when(sysDeptService.removeByIds(ids)).thenReturn(true);

        mockMvc.perform(delete("/api/dept/batch")
                        .param("ids", "1", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("success"));
    }

    @Test
    void deleteBatch_shouldReturnErrorWhenDeleteFails() throws Exception {
        List<Long> ids = Arrays.asList(1L, 2L);
        when(sysDeptService.removeByIds(ids)).thenReturn(false);

        mockMvc.perform(delete("/api/dept/batch")
                        .param("ids", "1", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").value("批量删除部门失败"));
    }

    @Test
    void checkDeptCodeExists_shouldReturnTrueWhenCodeExists() throws Exception {
        when(sysDeptService.checkDeptCodeExists("D001")).thenReturn(true);

        mockMvc.perform(get("/api/dept/check-code")
                        .param("deptCode", "D001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").value(true));
    }

    @Test
    void checkDeptCodeExists_shouldReturnFalseWhenCodeNotExists() throws Exception {
        when(sysDeptService.checkDeptCodeExists("D999")).thenReturn(false);

        mockMvc.perform(get("/api/dept/check-code")
                        .param("deptCode", "D999"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").value(false));
    }

    @Test
    void hasChildren_shouldReturnTrueWhenHasChildren() throws Exception {
        when(sysDeptService.hasChildren(1L)).thenReturn(true);

        mockMvc.perform(get("/api/dept/has-children/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").value(true));
    }

    @Test
    void hasChildren_shouldReturnFalseWhenNoChildren() throws Exception {
        when(sysDeptService.hasChildren(2L)).thenReturn(false);

        mockMvc.perform(get("/api/dept/has-children/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").value(false));
    }
}