package com.orchestrator.platform.coredomain.plugin;

import com.orchestrator.platform.common.id.EntityId;
import com.orchestrator.platform.coredomain.event.DomainEvents;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.valueobject.WorkspaceId;
import com.orchestrator.platform.domain.AggregateRoot;

import java.time.Instant;
import java.util.Set;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public final class PluginAggregate extends AggregateRoot {

    private final String pluginId;
    private final WorkspaceId workspaceId;
    private final PluginType pluginType;
    private final Set<String> capabilities;
    private final Version version;
    private PluginLifecycleState lifecycleState;

    public PluginAggregate(String pluginId,
                           WorkspaceId workspaceId,
                           PluginType pluginType,
                           Set<String> capabilities,
                           Version version,
                           Instant createdAt) {
        super(new EntityId(pluginId), 0L, createdAt, "system");
        this.pluginId = requireNonBlank(pluginId, "pluginId");
        this.workspaceId = workspaceId;
        this.pluginType = pluginType;
        this.capabilities = Set.copyOf(capabilities);
        this.version = version;
        this.lifecycleState = PluginLifecycleState.DRAFT;
    }

    public void validate() {
        if (capabilities.isEmpty()) {
            throw new IllegalStateException("plugin must declare capabilities");
        }
        lifecycleState = PluginLifecycleState.VALIDATED;
    }

    public void approve() {
        if (lifecycleState != PluginLifecycleState.VALIDATED) {
            throw new IllegalStateException("plugin must be validated before approval");
        }
        lifecycleState = PluginLifecycleState.APPROVED;
    }

    public void publish(Instant when) {
        if (lifecycleState != PluginLifecycleState.APPROVED) {
            throw new IllegalStateException("plugin must be approved before publish");
        }
        lifecycleState = PluginLifecycleState.PUBLISHED;
        registerEvent(new DomainEvents.PluginInstalled(pluginId, "tenant", workspaceId.value(), "project", when));
    }

    public PluginLifecycleState lifecycleState() {
        return lifecycleState;
    }
}