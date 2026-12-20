package com.unishop.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI uniShopOpenAPI() {
        return new OpenAPI().info(new Info().title("UniShop API").version("v1")
                .description("API REST de UniShop"));
    }
}
