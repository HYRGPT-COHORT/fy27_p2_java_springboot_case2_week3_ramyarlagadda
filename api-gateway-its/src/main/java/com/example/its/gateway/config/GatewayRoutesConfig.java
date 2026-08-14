package com.example.its.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configures routing rules for the API Gateway.
 *
 * <p>Routes requests to the appropriate user, project, and issue services
 * based on their API paths.</p>
 */
@Configuration
public class GatewayRoutesConfig {

    /**
     * Creates the route configuration for the API Gateway.
     *
     * @param builder builder used to create gateway routes
     * @return configured route locator
     */
    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
        return builder.routes()

                .route("user-service-route", route -> route
                        .path("/api/users", "/api/users/**")
                        .uri("http://localhost:8081"))

                .route("project-service-route", route -> route
                        .path("/api/projects", "/api/projects/**")
                        .uri("http://localhost:8082"))

                .route("issue-service-route", route -> route
                        .path("/api/issues", "/api/issues/**")
                        .uri("http://localhost:8083"))

                .build();
    }
}
