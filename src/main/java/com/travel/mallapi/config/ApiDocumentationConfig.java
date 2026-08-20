package com.travel.mallapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApiDocumentationConfig {
    @Bean
    public OpenAPI apiDocumentation() {
        return new OpenAPI().info(
                new Info()
                        .title("Travel Record API")
                        .version("1.0")
                        .description("Spring Boot를 이용한 Travel Record API 문서")
        );
    }
}
