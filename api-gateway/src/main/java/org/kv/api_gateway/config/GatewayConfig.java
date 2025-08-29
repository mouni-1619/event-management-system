package org.kv.api_gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {
    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("auth-service", r -> r.path("/api/auth/**")
                        .uri("lb://auth-service"))
//                .route("event-service", r -> r.path("/api/event/**")
//                        .uri("lb://event-service"))
//                .route("booking-service", r -> r.path("/api/booking/**")
//                        .uri("lb://booking-service"))
                .build();
    }
}
