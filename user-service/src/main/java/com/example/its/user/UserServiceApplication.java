package com.example.its.user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Main entry point for the User Service application.*/
@SpringBootApplication
@EnableFeignClients(basePackages = "com.example.its.user.client")
public class UserServiceApplication {

    /**
     * Starts the User Service application.
     */
    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
    }
}
