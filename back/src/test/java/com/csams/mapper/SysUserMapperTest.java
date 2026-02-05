package com.csams.mapper;

import com.csams.entity.SysUser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

@ExtendWith(SpringExtension.class)
@SpringBootTest
public class SysUserMapperTest {

    @Autowired
    private SysUserMapper sysUserMapper;

    private SysUser user;

    @BeforeEach
    void setUp() {
        // 初始化测试数据
        user = new SysUser();
        user.setFondsId(1L);
        user.setUserName("testuser" + System.currentTimeMillis());
        user.setRealName("测试用户");
        user.setPassword("$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH");
        user.setPhone("13800138001");
        user.setEmail("test@example.com");
        user.setStatus(1);
    }

    @Test
    void testInsert() {
        // 执行测试
        int result = sysUserMapper.insert(user);

        // 验证结果
        assertEquals(1, result);
        assertNotNull(user.getId());
    }

    @Test
    void testSelectById() {
        // 先插入数据
        sysUserMapper.insert(user);

        // 执行测试
        SysUser result = sysUserMapper.selectById(user.getId());

        // 验证结果
        assertNotNull(result);
        assertEquals(user.getUserName(), result.getUserName());
        assertEquals(user.getRealName(), result.getRealName());
    }

    @Test
    void testUpdateById() {
        // 先插入数据
        sysUserMapper.insert(user);

        // 修改数据
        user.setRealName("更新后的测试用户");

        // 执行测试
        int result = sysUserMapper.updateById(user);

        // 验证结果
        assertEquals(1, result);
        SysUser updatedUser = sysUserMapper.selectById(user.getId());
        assertEquals("更新后的测试用户", updatedUser.getRealName());
    }

    @Test
    void testDeleteById() {
        // 先插入数据
        sysUserMapper.insert(user);

        // 执行测试
        int result = sysUserMapper.deleteById(user.getId());

        // 验证结果
        assertEquals(1, result);
        SysUser deletedUser = sysUserMapper.selectById(user.getId());
        assertNull(deletedUser);
    }

    @Test
    void testSelectList() {
        // 先插入数据
        sysUserMapper.insert(user);

        // 执行测试
        List<SysUser> result = sysUserMapper.selectList(null);

        // 验证结果
        assertNotNull(result);
        assertFalse(result.isEmpty());
    }
}
