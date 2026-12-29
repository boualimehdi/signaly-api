package com.signaly.signalyapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI signalyOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Signaly API")
                        .description("Documentation de l'API REST Signaly")
                        .version("v1"));
    }
}
