package com.example.its.user.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configures the OpenAPI documentation for the User Service.
 */
@Configuration
public class OpenApiConfig {

    /**
     * Creates the OpenAPI metadata for the User Service APIs.
     *
     * @return OpenAPI configuration containing the API title, version,
     *         and description
     */
    @Bean
    public OpenAPI issueTrackingApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Issue Tracking System - User Service API")
                        .version("1.0")
                        .description(
                                "REST APIs for user registration, login, and user lookup."
                        ));
    }
}
