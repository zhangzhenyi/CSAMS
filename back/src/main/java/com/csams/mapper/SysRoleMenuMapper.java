package com.csams.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.csams.entity.SysRoleMenu;
import org.apache.ibatis.annotations.Mapper;

/**
 * 角色菜单关联Mapper
 */
@Mapper
public interface SysRoleMenuMapper extends BaseMapper<SysRoleMenu> {
}
