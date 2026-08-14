package com.example.its.issue;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Issue Service application.
 */
@SpringBootApplication
public class IssueServiceApplication {

    /**
     * Starts the Issue Service application.
     *
     * @param args command-line arguments passed during application startup
     */
    public static void main(String[] args) {
        SpringApplication.run(IssueServiceApplication.class, args);
    }
}
