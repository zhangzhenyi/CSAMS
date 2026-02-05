package com.csams.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.csams.entity.SysMenu;
import com.csams.vo.MenuVO;

import java.util.List;

/**
 * 菜单Service接口
 */
public interface SysMenuService extends IService<SysMenu> {

    /**
     * 获取菜单树
     *
     * @return 菜单树列表
     */
    List<MenuVO> getMenuTree();

    /**
     * 根据父ID查询菜单列表
     *
     * @param parentId 父菜单ID
     * @return 菜单列表
     */
    List<SysMenu> listByParentId(Long parentId);

    /**
     * 根据角色ID查询菜单列表
     *
     * @param roleId 角色ID
     * @return 菜单列表
     */
    List<SysMenu> listByRoleId(Long roleId);

    /**
     * 根据用户ID查询菜单树
     *
     * @param userId 用户ID
     * @return 菜单树列表
     */
    List<MenuVO> getMenuTreeByUserId(Long userId);

    /**
     * 获取所有菜单列表
     *
     * @return 菜单列表
     */
    List<SysMenu> listAll();

    /**
     * 检查菜单编码是否存在
     *
     * @param path 路由路径
     * @return 是否存在
     */
    boolean checkPathExists(String path);
}
