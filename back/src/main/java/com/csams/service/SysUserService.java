package com.csams.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.csams.entity.SysUser;

import java.util.List;

/**
 * 用户Service接口
 */
public interface SysUserService extends IService<SysUser> {

    /**
     * 根据用户名查询用户
     *
     * @param userName 用户名
     * @return 用户信息
     */
    SysUser getByUserName(String userName);

    /**
     * 根据手机号查询用户
     *
     * @param phone 手机号
     * @return 用户信息
     */
    SysUser getByPhone(String phone);

    /**
     * 分页查询用户
     *
     * @param current  当前页
     * @param size     每页大小
     * @param userName 用户名
     * @param realName 真实姓名
     * @return 分页结果
     */
    Page<SysUser> page(Long current, Long size, String userName, String realName);

    /**
     * 保存用户（检查用户名唯一性）
     *
     * @param user 用户信息
     * @return 是否成功
     */
    boolean saveUser(SysUser user);

    /**
     * 更新用户（检查用户名唯一性）
     *
     * @param user 用户信息
     * @return 是否成功
     */
    boolean updateUser(SysUser user);

    /**
     * 分配用户角色
     *
     * @param userId  用户ID
     * @param roleIds 角色ID列表
     */
    void assignRoles(Long userId, List<Long> roleIds);

    /**
     * 获取用户已分配的角色ID列表
     *
     * @param userId 用户ID
     * @return 角色ID列表
     */
    List<Long> getUserRoleIds(Long userId);
}
