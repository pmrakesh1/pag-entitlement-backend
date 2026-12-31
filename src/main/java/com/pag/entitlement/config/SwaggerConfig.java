package com.pag.entitlement.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI pagOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("PAG Entitlement API")
                .version("1.0.0")
                .description("Pension / GPF / Loan / Grievance services"));
    }
}
