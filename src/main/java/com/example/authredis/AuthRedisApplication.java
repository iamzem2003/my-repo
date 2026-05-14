package com.example.authredis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class AuthRedisApplication {

    public static void main(String[] args) {
        SpringApplication.run(AuthRedisApplication.class, args);
    }
}
