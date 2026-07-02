package com.orchestrator.app.server.config;

import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class LifecycleLoggingConfiguration implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(LifecycleLoggingConfiguration.class);

    private final PlatformServerProperties properties;

    public LifecycleLoggingConfiguration(PlatformServerProperties properties) {
        this.properties = properties;
    }

    @Override
    public void run(ApplicationArguments args) {
        log.info("Orchestration server started in {} profile", properties.getEnvironment());
        log.info("API available at http://localhost:8080/api/v1");
        log.info("Actuator health at http://localhost:8080/actuator/health");
        log.info("OpenAPI UI at http://localhost:8080/swagger-ui/index.html");
    }

    @PreDestroy
    public void onShutdown() {
        log.info("Orchestration server shutdown requested. Draining in-flight requests.");
    }
}
