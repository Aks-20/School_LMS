package com.ncu.school.apigateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.cloud.gateway.route.RouteLocator;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
            .route("courseservice", r -> r.path("/courses/**")
                .uri("lb://courseservice"))
            .route("enrollmentservice", r -> r.path("/enrollments/**")
                .uri("lb://enrollmentservice"))
            .route("studentservice", r -> r.path("/students/**")
                .uri("lb://studentservice"))
            .build();
    }
}
