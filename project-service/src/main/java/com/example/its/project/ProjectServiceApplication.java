package com.example.its.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Main entry point for the Project Service application.
 *
 * <p>Enables Spring Boot auto-configuration and Feign clients
 * used for communication with other services.</p>
 */
@SpringBootApplication
@EnableFeignClients(basePackages = "com.example.its.project.client")
public class ProjectServiceApplication {

    /**
     * Starts the Project Service application.
     */
    public static void main(String[] args) {
        SpringApplication.run(ProjectServiceApplication.class, args);
    }
}
