package com.csams.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.csams.entity.SysUserRole;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户角色关联Mapper
 */
@Mapper
public interface SysUserRoleMapper extends BaseMapper<SysUserRole> {
}
