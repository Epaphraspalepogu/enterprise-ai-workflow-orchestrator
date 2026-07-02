package com.orchestrator.platform.coredomain.workspace;

import com.orchestrator.platform.common.id.EntityId;
import com.orchestrator.platform.coredomain.event.DomainEvents;
import com.orchestrator.platform.coredomain.valueobject.PermissionId;
import com.orchestrator.platform.coredomain.valueobject.ProjectId;
import com.orchestrator.platform.coredomain.valueobject.RoleId;
import com.orchestrator.platform.coredomain.valueobject.SecretReference;
import com.orchestrator.platform.coredomain.valueobject.UserId;
import com.orchestrator.platform.coredomain.valueobject.WorkspaceId;
import com.orchestrator.platform.domain.AggregateRoot;

import java.time.Instant;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public final class WorkspaceAggregate extends AggregateRoot {

    private final WorkspaceId workspaceId;
    private final Set<ProjectId> projects = new HashSet<>();
    private final Set<UserId> members = new HashSet<>();
    private final Map<RoleId, Set<PermissionId>> roles = new HashMap<>();
    private final Map<String, SecretReference> secrets = new HashMap<>();
    private final Set<String> policies = new HashSet<>();
    private final Map<String, String> settings = new HashMap<>();

    public WorkspaceAggregate(WorkspaceId workspaceId, UserId createdBy, Instant createdAt) {
        super(new EntityId(workspaceId.value()), 0L, createdAt, createdBy.value());
        this.workspaceId = workspaceId;
        members.add(createdBy);
        registerEvent(new DomainEvents.WorkspaceCreated(workspaceId.value(), "tenant", "project", createdAt));
    }

    public void addProject(ProjectId projectId) {
        projects.add(projectId);
    }

    public void addMember(UserId userId) {
        members.add(userId);
    }

    public void assignRole(RoleId roleId, Set<PermissionId> permissions) {
        roles.put(roleId, Set.copyOf(permissions));
    }

    public void registerSecret(String key, SecretReference reference) {
        secrets.put(requireNonBlank(key, "secret key"), reference);
    }

    public void addPolicy(String policyId) {
        policies.add(requireNonBlank(policyId, "policyId"));
    }

    public void putSetting(String key, String value) {
        settings.put(requireNonBlank(key, "setting key"), requireNonBlank(value, "setting value"));
    }
}