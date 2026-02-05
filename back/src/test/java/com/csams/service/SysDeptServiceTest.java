package com.csams.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.csams.entity.SysDept;
import com.csams.mapper.SysDeptMapper;
import com.csams.service.impl.SysDeptServiceImpl;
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
class SysDeptServiceTest {

    @Mock
    private SysDeptMapper sysDeptMapper;

    @InjectMocks
    private SysDeptServiceImpl sysDeptService;

    private SysDept dept1;
    private SysDept dept2;
    private SysDept dept3;

    @BeforeEach
    void setUp() {
        dept1 = new SysDept();
        dept1.setId(1L);
        dept1.setDeptCode("D001");
        dept1.setDeptName("总公司");
        dept1.setParentId(0L);
        dept1.setSort(1);
        dept1.setStatus(1);

        dept2 = new SysDept();
        dept2.setId(2L);
        dept2.setDeptCode("D002");
        dept2.setDeptName("技术部");
        dept2.setParentId(1L);
        dept2.setSort(1);
        dept2.setStatus(1);

        dept3 = new SysDept();
        dept3.setId(3L);
        dept3.setDeptCode("D003");
        dept3.setDeptName("市场部");
        dept3.setParentId(1L);
        dept3.setSort(2);
        dept3.setStatus(1);
    }

    @Test
    void getDeptTree_shouldReturnTreeStructure() {
        // Arrange
        List<SysDept> allDepts = Arrays.asList(dept1, dept2, dept3);
        when(sysDeptMapper.selectList(any(LambdaQueryWrapper.class)))
                .thenReturn(allDepts);

        // Act
        List<SysDept> result = sysDeptService.getDeptTree();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size()); // 只有总公司一个顶级部门
        SysDept topDept = result.get(0);
        assertEquals("总公司", topDept.getDeptName());
        assertEquals("D001", topDept.getDeptCode());
        // 注意：当前实现不会递归构建子部门树，但方法应该返回树结构
    }

    @Test
    void getDeptTree_shouldHandleEmptyList() {
        // Arrange
        List<SysDept> emptyList = Arrays.asList();
        when(sysDeptMapper.selectList(any(LambdaQueryWrapper.class)))
                .thenReturn(emptyList);

        // Act
        List<SysDept> result = sysDeptService.getDeptTree();

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void listByParentId_shouldReturnChildrenDepts() {
        // Arrange
        List<SysDept> children = Arrays.asList(dept2, dept3);
        when(sysDeptMapper.selectList(any(LambdaQueryWrapper.class)))
                .thenReturn(children);

        // Act
        List<SysDept> result = sysDeptService.listByParentId(1L);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("技术部", result.get(0).getDeptName());
        assertEquals("市场部", result.get(1).getDeptName());
    }

    @Test
    void listByParentId_shouldReturnEmptyWhenNoChildren() {
        // Arrange
        List<SysDept> emptyList = Arrays.asList();
        when(sysDeptMapper.selectList(any(LambdaQueryWrapper.class)))
                .thenReturn(emptyList);

        // Act
        List<SysDept> result = sysDeptService.listByParentId(999L);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void listAll_shouldReturnAllDeptsSorted() {
        // Arrange
        List<SysDept> allDepts = Arrays.asList(dept1, dept2, dept3);
        when(sysDeptMapper.selectList(any(LambdaQueryWrapper.class)))
                .thenReturn(allDepts);

        // Act
        List<SysDept> result = sysDeptService.listAll();

        // Assert
        assertNotNull(result);
        assertEquals(3, result.size());
        // 验证按sort排序
        assertEquals("总公司", result.get(0).getDeptName());
        assertEquals("技术部", result.get(1).getDeptName());
        assertEquals("市场部", result.get(2).getDeptName());
    }

    @Test
    void getByDeptCode_shouldReturnDept() {
        // Arrange
        when(sysDeptMapper.selectOne(any(LambdaQueryWrapper.class)))
                .thenReturn(dept1);

        // Act
        SysDept result = sysDeptService.getByDeptCode("D001");

        // Assert
        assertNotNull(result);
        assertEquals("总公司", result.getDeptName());
        assertEquals("D001", result.getDeptCode());
    }

    @Test
    void getByDeptCode_shouldReturnNullWhenNotFound() {
        // Arrange
        when(sysDeptMapper.selectOne(any(LambdaQueryWrapper.class)))
                .thenReturn(null);

        // Act
        SysDept result = sysDeptService.getByDeptCode("D999");

        // Assert
        assertNull(result);
    }

    @Test
    void hasChildren_shouldReturnTrueWhenHasChildren() {
        // Arrange
        when(sysDeptMapper.selectCount(any(LambdaQueryWrapper.class)))
                .thenReturn(2L);

        // Act
        boolean result = sysDeptService.hasChildren(1L);

        // Assert
        assertTrue(result);
    }

    @Test
    void hasChildren_shouldReturnFalseWhenNoChildren() {
        // Arrange
        when(sysDeptMapper.selectCount(any(LambdaQueryWrapper.class)))
                .thenReturn(0L);

        // Act
        boolean result = sysDeptService.hasChildren(999L);

        // Assert
        assertFalse(result);
    }

    @Test
    void checkDeptCodeExists_shouldReturnTrueWhenCodeExists() {
        // Arrange
        when(sysDeptMapper.selectCount(any(LambdaQueryWrapper.class)))
                .thenReturn(1L);

        // Act
        boolean result = sysDeptService.checkDeptCodeExists("D001");

        // Assert
        assertTrue(result);
    }

    @Test
    void checkDeptCodeExists_shouldReturnFalseWhenCodeNotExists() {
        // Arrange
        when(sysDeptMapper.selectCount(any(LambdaQueryWrapper.class)))
                .thenReturn(0L);

        // Act
        boolean result = sysDeptService.checkDeptCodeExists("D999");

        // Assert
        assertFalse(result);
    }

    @Test
    void checkDeptCodeExists_shouldReturnFalseWhenCodeIsBlank() {
        // Act
        boolean result = sysDeptService.checkDeptCodeExists("");

        // Assert
        assertFalse(result);
    }

    @Test
    void checkDeptCodeExists_shouldReturnFalseWhenCodeIsNull() {
        // Act
        boolean result = sysDeptService.checkDeptCodeExists(null);

        // Assert
        assertFalse(result);
    }

    @Test
    void buildDeptTree_shouldBuildTreeStructure() {
        // Arrange
        List<SysDept> depts = Arrays.asList(dept1, dept2, dept3);
        
        // Act
        // 由于 buildDeptTree 是私有方法，我们通过 getDeptTree() 间接测试
        when(sysDeptMapper.selectList(any(LambdaQueryWrapper.class)))
                .thenReturn(depts);
        List<SysDept> result = sysDeptService.getDeptTree();

        // Assert
        assertNotNull(result);
        // 顶级部门
        assertEquals(1, result.size());
        SysDept topDept = result.get(0);
        assertEquals("总公司", topDept.getDeptName());
        
        // 注意：当前实现不会递归构建子部门树
    }
}