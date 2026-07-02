package com.orchestrator.app.server;

import com.orchestrator.app.server.config.PlatformServerProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication(scanBasePackages = "com.orchestrator")
@EnableConfigurationProperties(PlatformServerProperties.class)
public class OrchestrationServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrchestrationServerApplication.class, args);
    }
}
