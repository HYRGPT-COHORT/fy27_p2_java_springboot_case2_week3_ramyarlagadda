package com.example.its.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Main entry point for the API Gateway application.
 *
 * <p>
 * This class starts the Spring Boot application and enables service discovery
 * for communication with registered microservices.
 * </p>
 */
@SpringBootApplication
@EnableDiscoveryClient
public class ApiGatewayItsApplication {

    /**
     * Starts the API Gateway application.
     *
     * @param args command-line arguments passed to the application
     */
    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayItsApplication.class, args);
    }
}

