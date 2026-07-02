package com.orchestrator.platform.apiplatform.integration;

import com.orchestrator.platform.registry.discovery.RegistryDiscoveryService;

public interface RegistryGateway {
    RegistryDiscoveryService discoveryService();
}