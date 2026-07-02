package com.orchestrator.platform.toolruntime.security;

import com.orchestrator.platform.coredomain.valueobject.SecretReference;

public interface SecretResolver {
    String resolve(SecretReference reference);
}