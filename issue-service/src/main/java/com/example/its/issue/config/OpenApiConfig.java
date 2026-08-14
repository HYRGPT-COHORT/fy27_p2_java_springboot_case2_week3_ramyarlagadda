package com.example.its.issue.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configures OpenAPI documentation for the Issue Service.
 */
@Configuration
public class OpenApiConfig {

    /**
     * Creates the OpenAPI metadata for the Issue Service APIs.
     */
    @Bean
    public OpenAPI issueTrackingOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Issue Tracking System - Issue Service API")
                        .version("1.0")
                        .description(
                                "REST APIs for creating, retrieving, updating, and filtering issues."
                        ));
    }
}
