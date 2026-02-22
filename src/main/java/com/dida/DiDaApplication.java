package com.dida;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@MapperScan("com.dida.mapper")
public class DiDaApplication {
    public static void main(String[] args) {
        SpringApplication.run(DiDaApplication.class, args);
    }
}
