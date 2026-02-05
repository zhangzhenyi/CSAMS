package com.csams.util;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * 密码更新工具类
 * 用于直接修改数据库中的用户密码
 */
public class PasswordUpdater {

    public static void main(String[] args) {
        // 数据库连接信息
        String url = "jdbc:mysql://localhost:3306/csams?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai";
        String username = "root";
        String password = "123456";

        // 要更新的用户信息
        String targetUsername = "admin";
        String newPassword = "Admin@123";

        // 创建密码编码器
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        String encodedPassword = passwordEncoder.encode(newPassword);

        // 连接数据库并更新密码
        try (Connection connection = DriverManager.getConnection(url, username, password)) {
            String sql = "UPDATE sys_user SET password = ? WHERE user_name = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, encodedPassword);
            statement.setString(2, targetUsername);

            int rowsUpdated = statement.executeUpdate();
            if (rowsUpdated > 0) {
                System.out.println("密码更新成功！");
                System.out.println("用户: " + targetUsername);
                System.out.println("新密码: " + newPassword);
                System.out.println("加密后的密码: " + encodedPassword);
            } else {
                System.out.println("用户不存在，密码更新失败！");
            }
        } catch (SQLException e) {
            System.out.println("数据库操作失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
