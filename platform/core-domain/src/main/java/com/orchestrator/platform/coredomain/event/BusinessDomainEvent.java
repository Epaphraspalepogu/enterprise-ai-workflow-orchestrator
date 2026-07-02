package com.orchestrator.platform.coredomain.event;

import com.orchestrator.platform.domain.DomainEvent;

public interface BusinessDomainEvent extends DomainEvent {
    String tenantId();

    String workspaceId();

    String projectId();
}