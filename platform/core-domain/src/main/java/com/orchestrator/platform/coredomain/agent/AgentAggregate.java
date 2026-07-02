package com.orchestrator.platform.coredomain.agent;

import com.orchestrator.platform.common.id.EntityId;
import com.orchestrator.platform.coredomain.event.DomainEvents;
import com.orchestrator.platform.coredomain.valueobject.AgentId;
import com.orchestrator.platform.coredomain.valueobject.JsonSchema;
import com.orchestrator.platform.coredomain.valueobject.ModelIdentifier;
import com.orchestrator.platform.coredomain.valueobject.PromptReference;
import com.orchestrator.platform.coredomain.valueobject.ToolReference;
import com.orchestrator.platform.coredomain.valueobject.UserId;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.valueobject.WorkspaceId;
import com.orchestrator.platform.domain.AggregateRoot;

import java.time.Instant;
import java.util.Set;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public final class AgentAggregate extends AggregateRoot {

    private final AgentId agentId;
    private final WorkspaceId workspaceId;
    private String name;
    private String description;
    private PromptReference promptReference;
    private Set<String> capabilities;
    private JsonSchema inputSchema;
    private JsonSchema outputSchema;
    private Set<ToolReference> requiredTools;
    private Set<ModelIdentifier> supportedModels;
    private Version version;
    private AgentLifecycleState lifecycleState;

    public AgentAggregate(AgentId agentId,
                          WorkspaceId workspaceId,
                          String name,
                          String description,
                          PromptReference promptReference,
                          Set<String> capabilities,
                          JsonSchema inputSchema,
                          JsonSchema outputSchema,
                          Set<ToolReference> requiredTools,
                          Set<ModelIdentifier> supportedModels,
                          Version version,
                          UserId createdBy,
                          Instant createdAt) {
        super(new EntityId(agentId.value()), 0L, createdAt, createdBy.value());
        this.agentId = agentId;
        this.workspaceId = workspaceId;
        this.name = requireNonBlank(name, "agentName");
        this.description = requireNonBlank(description, "agentDescription");
        this.promptReference = promptReference;
        this.capabilities = Set.copyOf(capabilities);
        this.inputSchema = inputSchema;
        this.outputSchema = outputSchema;
        this.requiredTools = Set.copyOf(requiredTools);
        this.supportedModels = Set.copyOf(supportedModels);
        this.version = version;
        this.lifecycleState = AgentLifecycleState.DRAFT;
        validate();
        registerEvent(new DomainEvents.AgentRegistered(agentId.value(), "tenant", workspaceId.value(), "project", createdAt));
    }

    public void validate() {
        if (promptReference == null || inputSchema == null || outputSchema == null) {
            throw new IllegalStateException("agent metadata must be complete");
        }
        if (capabilities.isEmpty() || supportedModels.isEmpty()) {
            throw new IllegalStateException("agent capabilities and supported models are required");
        }
        lifecycleState = AgentLifecycleState.VALIDATED;
    }

    public void approve() {
        if (lifecycleState != AgentLifecycleState.VALIDATED) {
            throw new IllegalStateException("agent must be validated before approval");
        }
        lifecycleState = AgentLifecycleState.APPROVED;
    }

    public void publish() {
        if (lifecycleState != AgentLifecycleState.APPROVED) {
            throw new IllegalStateException("agent must be approved before publish");
        }
        lifecycleState = AgentLifecycleState.PUBLISHED;
    }

    public void deprecate() {
        if (lifecycleState != AgentLifecycleState.PUBLISHED) {
            throw new IllegalStateException("only published agent can be deprecated");
        }
        lifecycleState = AgentLifecycleState.DEPRECATED;
    }

    public void archive() {
        lifecycleState = AgentLifecycleState.ARCHIVED;
    }

    public AgentLifecycleState lifecycleState() {
        return lifecycleState;
    }

    public Version semanticVersion() {
        return version;
    }
}