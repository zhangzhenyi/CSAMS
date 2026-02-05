package com.csams.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.csams.entity.SysMenu;
import com.csams.mapper.SysMenuMapper;
import com.csams.mapper.SysRoleMenuMapper;
import com.csams.service.SysMenuService;
import com.csams.vo.MenuVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 菜单Service实现
 */
@Service
@RequiredArgsConstructor
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenu> implements SysMenuService {

    private final SysRoleMenuMapper sysRoleMenuMapper;

    @Override
    public List<MenuVO> getMenuTree() {
        List<SysMenu> menuList = listAll();
        return buildMenuTree(menuList, 0L);
    }

    @Override
    public List<SysMenu> listByParentId(Long parentId) {
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysMenu::getParentId, parentId);
        wrapper.orderByAsc(SysMenu::getSortOrder);
        return baseMapper.selectList(wrapper);
    }

    @Override
    public List<SysMenu> listByRoleId(Long roleId) {
        return baseMapper.selectMenusByRoleId(roleId);
    }

    @Override
    public List<MenuVO> getMenuTreeByUserId(Long userId) {
        List<SysMenu> menuList = baseMapper.selectMenusByUserId(userId);
        return buildMenuTree(menuList, 0L);
    }

    @Override
    public List<SysMenu> listAll() {
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(SysMenu::getSortOrder);
        return baseMapper.selectList(wrapper);
    }

    @Override
    public boolean checkPathExists(String path) {
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysMenu::getPath, path);
        return baseMapper.selectCount(wrapper) > 0;
    }

    /**
     * 构建菜单树
     *
     * @param menuList 菜单列表
     * @param parentId 父菜单ID
     * @return 菜单树列表
     */
    private List<MenuVO> buildMenuTree(List<SysMenu> menuList, Long parentId) {
        List<MenuVO> tree = new ArrayList<>();
        
        for (SysMenu menu : menuList) {
            if (menu.getParentId().equals(parentId)) {
                MenuVO vo = new MenuVO();
                BeanUtils.copyProperties(menu, vo);
                vo.setChildren(buildMenuTree(menuList, menu.getId()));
                tree.add(vo);
            }
        }
        
        return tree;
    }
}
