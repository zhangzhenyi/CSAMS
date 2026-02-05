package com.csams;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 工地电子档案管理系统 - 主启动类
 */
@SpringBootApplication
public class CsamsApplication {

    public static void main(String[] args) {
        SpringApplication.run(CsamsApplication.class, args);
        System.out.println("========================================");
        System.out.println("工地电子档案管理系统启动成功!");
        System.out.println("API文档地址: http://localhost:8080/api/doc.html");
        System.out.println("========================================");
    }
}
