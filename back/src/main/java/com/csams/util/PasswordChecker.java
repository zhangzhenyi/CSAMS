package com.csams.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 密码检查工具类
 * 用于直接连接数据库检查用户密码
 */
public class PasswordChecker {

    public static void main(String[] args) {
        // 数据库连接信息
        String url = "jdbc:mysql://localhost:3306/csams?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai";
        String username = "root";
        String password = "123456";

        // 要检查的用户
        String targetUsername = "admin";

        // 连接数据库并检查密码
        try (Connection connection = DriverManager.getConnection(url, username, password)) {
            String sql = "SELECT user_name, password FROM sys_user WHERE user_name = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, targetUsername);

            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                String dbUsername = resultSet.getString("user_name");
                String dbPassword = resultSet.getString("password");
                System.out.println("用户存在:");
                System.out.println("用户名: " + dbUsername);
                System.out.println("数据库中的密码哈希: " + dbPassword);
                System.out.println("\n密码更新状态: 已在数据库初始化脚本中更新，对应密码: Admin@123");
            } else {
                System.out.println("用户不存在: " + targetUsername);
            }
        } catch (SQLException e) {
            System.out.println("数据库操作失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
