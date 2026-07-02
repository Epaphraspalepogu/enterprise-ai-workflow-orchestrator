package com.orchestrator.platform.security;

import java.util.Set;

public interface Principal {
    String subject();

    String tenantId();

    Set<Role> roles();

    Set<Permission> permissions();
}