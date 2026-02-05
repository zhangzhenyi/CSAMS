package com.csams.util;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * 密码生成工具类
 * 用于生成BCrypt加密的密码
 */
public class PasswordGenerator {

    public static void main(String[] args) {
        // 要生成的密码
        String password = "Admin@123";
        
        // 创建密码编码器
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        
        // 生成加密后的密码
        String encodedPassword = passwordEncoder.encode(password);
        
        // 输出结果
        System.out.println("原始密码: " + password);
        System.out.println("加密后的密码: " + encodedPassword);
        System.out.println("\n请将加密后的密码复制到数据库初始化脚本中");
    }
}
