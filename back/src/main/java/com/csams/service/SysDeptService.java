package com.csams.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.csams.entity.SysDept;

import java.util.List;

/**
 * 部门Service接口
 */
public interface SysDeptService extends IService<SysDept> {

    /**
     * 获取部门树
     *
     * @return 部门树列表
     */
    List<SysDept> getDeptTree();

    /**
     * 根据父ID查询部门列表
     *
     * @param parentId 父部门ID
     * @return 部门列表
     */
    List<SysDept> listByParentId(Long parentId);

    /**
     * 获取所有部门列表
     *
     * @return 部门列表
     */
    List<SysDept> listAll();

    /**
     * 根据部门编码查询部门
     *
     * @param deptCode 部门编码
     * @return 部门信息
     */
    SysDept getByDeptCode(String deptCode);

    /**
     * 检查部门是否有子部门
     *
     * @param deptId 部门ID
     * @return 是否有子部门
     */
    boolean hasChildren(Long deptId);

    /**
     * 检查部门编码是否存在
     *
     * @param deptCode 部门编码
     * @return 是否存在
     */
    boolean checkDeptCodeExists(String deptCode);
}
