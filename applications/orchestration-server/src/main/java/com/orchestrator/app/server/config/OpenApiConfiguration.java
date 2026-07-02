package com.orchestrator.app.server.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {

    @Bean
    public OpenAPI orchestrationOpenApi() {
        return new OpenAPI().info(new Info()
                .title("AI Workflow Orchestration Platform API")
                .version("RC1")
                .description("Executable API surface for workflow orchestration, runtime, and registry features")
                .contact(new Contact().name("Platform Team")));
    }
}
