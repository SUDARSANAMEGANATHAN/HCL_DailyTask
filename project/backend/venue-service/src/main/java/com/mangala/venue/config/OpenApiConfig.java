package com.mangala.venue.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI venueOpenAPI() {

        return new OpenAPI()
            .info(new Info()
                .title("Mangala Venues - Venue Service API")
                .description(
                    "Wedding Hall and Venue Booking System - JFS-59")
                .version("1.0.0"));
    }
}
