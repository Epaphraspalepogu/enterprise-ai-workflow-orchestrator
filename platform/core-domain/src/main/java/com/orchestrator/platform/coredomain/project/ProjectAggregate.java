package com.orchestrator.platform.coredomain.project;

import com.orchestrator.platform.common.id.EntityId;
import com.orchestrator.platform.coredomain.event.DomainEvents;
import com.orchestrator.platform.coredomain.valueobject.ProjectId;
import com.orchestrator.platform.coredomain.valueobject.UserId;
import com.orchestrator.platform.coredomain.valueobject.WorkspaceId;
import com.orchestrator.platform.domain.AggregateRoot;

import java.time.Instant;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public final class ProjectAggregate extends AggregateRoot {

    private final ProjectId projectId;
    private final WorkspaceId workspaceId;
    private String name;
    private String description;
    private final UserId owner;

    public ProjectAggregate(ProjectId projectId,
                            WorkspaceId workspaceId,
                            String name,
                            String description,
                            UserId owner,
                            Instant createdAt) {
        super(new EntityId(projectId.value()), 0L, createdAt, owner.value());
        this.projectId = projectId;
        this.workspaceId = workspaceId;
        this.name = requireNonBlank(name, "projectName");
        this.description = requireNonBlank(description, "projectDescription");
        this.owner = owner;
        registerEvent(new DomainEvents.ProjectCreated(projectId.value(), "tenant", workspaceId.value(), createdAt));
    }

    public ProjectId projectId() {
        return projectId;
    }
}