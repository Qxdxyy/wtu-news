package com.wtu.news;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@ComponentScan(basePackages = {"controller", "service", "scheduler", "com.wtu.news"})
@MapperScan("mapper")
@EnableScheduling
public class WtuNewsServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(WtuNewsServerApplication.class, args);
    }
}

