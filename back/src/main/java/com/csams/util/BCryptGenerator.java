package com.csams.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * BCrypt密码生成器
 * 用于生成BCrypt加密的密码
 */
public class BCryptGenerator {

    public static void main(String[] args) {
        // 要生成的密码
        String password = "Admin@123";
        
        // 创建BCrypt密码编码器
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        // 生成加密后的密码
        String encodedPassword = encoder.encode(password);
        
        // 输出结果
        System.out.println("原始密码: " + password);
        System.out.println("BCrypt加密后的密码: " + encodedPassword);
        System.out.println("\n请将此加密密码更新到数据库中");
    }
}
