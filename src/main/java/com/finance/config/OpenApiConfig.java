package com.finance.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI financialApi() {

        return new OpenAPI()
                .info(
                        new Info()
                                .title("Financial Transaction Processing API")
                                .version("1.0")
                                .description("Spring Boot Financial Transaction Processing Service")
                );
    }
}
