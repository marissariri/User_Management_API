package com.example.miniprojectapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class MiniProjectApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(MiniProjectApiApplication.class, args);
    }

}
