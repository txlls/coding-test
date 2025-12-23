package com.code;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;


/**
 * @author tanxuelin
 * @date 2022/04/30 14:43
 */

@SpringBootApplication
@EnableTransactionManagement
@MapperScan("com.code.auth.mapper")
public class CodeTestAuthApplication {
    public static void main(String[] args) {
        SpringApplication.run(CodeTestAuthApplication.class, args);
        System.out.println("CodeTestAuthApplication 启动成功");
    }

}

