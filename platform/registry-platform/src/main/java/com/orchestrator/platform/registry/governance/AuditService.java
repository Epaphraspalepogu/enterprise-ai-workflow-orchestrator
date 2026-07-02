package com.orchestrator.platform.registry.governance;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;

public interface AuditService {
    void record(RegistryReference reference, AuditRecord record);

    List<AuditRecord> history(RegistryReference reference);
}