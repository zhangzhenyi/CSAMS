package com.csams.util;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

/**
 * 登录测试工具类
 * 用于测试登录接口
 */
public class LoginTester {

    public static void main(String[] args) {
        try {
            // 创建URL对象
            URL url = new URL("http://localhost:8080/api/auth/login");
            
            // 打开连接
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            
            // 设置请求方法
            conn.setRequestMethod("POST");
            
            // 设置请求头
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("Accept", "application/json");
            
            // 允许输入输出
            conn.setDoOutput(true);
            conn.setDoInput(true);
            
            // 准备请求数据
            String jsonInputString = "{\"username\": \"admin\", \"password\": \"Admin@123\"}";
            
            // 写入请求数据
            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes("utf-8");
                os.write(input, 0, input.length);
            }
            
            // 获取响应状态码
            int responseCode = conn.getResponseCode();
            System.out.println("Response Code: " + responseCode);
            
            // 读取响应数据
            Scanner scanner;
            if (responseCode == 200) {
                scanner = new Scanner(conn.getInputStream(), "utf-8");
            } else {
                scanner = new Scanner(conn.getErrorStream(), "utf-8");
            }
            String response = scanner.useDelimiter("\\A").next();
            System.out.println("Response:");
            System.out.println(response);
            
            // 关闭连接
            conn.disconnect();
            scanner.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
