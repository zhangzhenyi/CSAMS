package com.csams.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.csams.entity.SysDept;
import com.csams.mapper.SysDeptMapper;
import com.csams.service.SysDeptService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 部门Service实现
 */
@Service
public class SysDeptServiceImpl extends ServiceImpl<SysDeptMapper, SysDept> implements SysDeptService {

    @Override
    public List<SysDept> getDeptTree() {
        List<SysDept> deptList = listAll();
        return buildDeptTree(deptList, 0L);
    }

    @Override
    public List<SysDept> listByParentId(Long parentId) {
        LambdaQueryWrapper<SysDept> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysDept::getParentId, parentId);
        wrapper.orderByAsc(SysDept::getSortOrder);
        return baseMapper.selectList(wrapper);
    }

    @Override
    public List<SysDept> listAll() {
        LambdaQueryWrapper<SysDept> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(SysDept::getSortOrder);
        return baseMapper.selectList(wrapper);
    }

    @Override
    public SysDept getByDeptCode(String deptCode) {
        LambdaQueryWrapper<SysDept> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysDept::getDeptCode, deptCode);
        return baseMapper.selectOne(wrapper);
    }

    @Override
    public boolean hasChildren(Long deptId) {
        LambdaQueryWrapper<SysDept> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysDept::getParentId, deptId);
        return baseMapper.selectCount(wrapper) > 0;
    }

    @Override
    public boolean checkDeptCodeExists(String deptCode) {
        if (StringUtils.isBlank(deptCode)) {
            return false;
        }
        LambdaQueryWrapper<SysDept> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysDept::getDeptCode, deptCode);
        return baseMapper.selectCount(wrapper) > 0;
    }

    /**
     * 构建部门树
     *
     * @param deptList 部门列表
     * @param parentId 父部门ID
     * @return 部门树列表
     */
    private List<SysDept> buildDeptTree(List<SysDept> deptList, Long parentId) {
        List<SysDept> tree = new ArrayList<>();
        
        for (SysDept dept : deptList) {
            if (dept.getParentId().equals(parentId)) {
                // 递归查找子部门
                List<SysDept> children = buildDeptTree(deptList, dept.getId());
                dept.setChildren(children);
                tree.add(dept);
            }
        }
        
        return tree;
    }
}
