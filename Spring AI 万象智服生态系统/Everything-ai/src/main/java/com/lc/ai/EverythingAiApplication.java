package com.lc.ai;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.lc.ai.mapper")
@SpringBootApplication
public class EverythingAiApplication {

    public static void main(String[] args) {
        SpringApplication.run(EverythingAiApplication.class, args);
    }

}
