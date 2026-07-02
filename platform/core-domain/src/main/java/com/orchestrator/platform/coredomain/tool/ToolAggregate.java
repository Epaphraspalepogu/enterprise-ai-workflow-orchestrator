package com.orchestrator.platform.coredomain.tool;

import com.orchestrator.platform.common.id.EntityId;
import com.orchestrator.platform.coredomain.event.DomainEvents;
import com.orchestrator.platform.coredomain.valueobject.JsonSchema;
import com.orchestrator.platform.coredomain.valueobject.SecretReference;
import com.orchestrator.platform.coredomain.valueobject.ToolId;
import com.orchestrator.platform.coredomain.valueobject.UserId;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.valueobject.WorkspaceId;
import com.orchestrator.platform.domain.AggregateRoot;

import java.time.Instant;
import java.util.Map;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public final class ToolAggregate extends AggregateRoot {

    private final ToolId toolId;
    private final WorkspaceId workspaceId;
    private final ToolType toolType;
    private String name;
    private String description;
    private JsonSchema inputSchema;
    private JsonSchema outputSchema;
    private Map<String, String> configurationMetadata;
    private SecretReference secretReference;
    private Version version;
    private ToolLifecycleState lifecycleState;

    public ToolAggregate(ToolId toolId,
                         WorkspaceId workspaceId,
                         ToolType toolType,
                         String name,
                         String description,
                         JsonSchema inputSchema,
                         JsonSchema outputSchema,
                         Map<String, String> configurationMetadata,
                         SecretReference secretReference,
                         Version version,
                         UserId createdBy,
                         Instant createdAt) {
        super(new EntityId(toolId.value()), 0L, createdAt, createdBy.value());
        this.toolId = toolId;
        this.workspaceId = workspaceId;
        this.toolType = toolType;
        this.name = requireNonBlank(name, "toolName");
        this.description = requireNonBlank(description, "toolDescription");
        this.inputSchema = inputSchema;
        this.outputSchema = outputSchema;
        this.configurationMetadata = Map.copyOf(configurationMetadata);
        this.secretReference = secretReference;
        this.version = version;
        this.lifecycleState = ToolLifecycleState.DRAFT;
        validate();
        registerEvent(new DomainEvents.ToolRegistered(toolId.value(), "tenant", workspaceId.value(), "project", createdAt));
    }

    public void validate() {
        if (toolType == null || inputSchema == null || outputSchema == null) {
            throw new IllegalStateException("tool definitions must be valid");
        }
        lifecycleState = ToolLifecycleState.VALIDATED;
    }

    public void approve() {
        if (lifecycleState != ToolLifecycleState.VALIDATED) {
            throw new IllegalStateException("tool must be validated before approval");
        }
        lifecycleState = ToolLifecycleState.APPROVED;
    }

    public void publish() {
        if (lifecycleState != ToolLifecycleState.APPROVED) {
            throw new IllegalStateException("tool must be approved before publish");
        }
        lifecycleState = ToolLifecycleState.PUBLISHED;
    }

    public ToolLifecycleState lifecycleState() {
        return lifecycleState;
    }
}