package com.orchestrator.platform.coredomain.event;

import com.orchestrator.platform.coredomain.valueobject.ApprovalStatus;
import com.orchestrator.platform.coredomain.valueobject.ExecutionStatus;
import com.orchestrator.platform.coredomain.valueobject.Version;

import java.time.Instant;

public final class DomainEvents {

    private DomainEvents() {
    }

    public record WorkflowCreated(String workflowId, String tenantId, String workspaceId, String projectId,
                                  Instant occurredAt) implements BusinessDomainEvent {
        @Override
        public String eventName() {
            return "workflow.created.v1";
        }
    }

    public record WorkflowPublished(String workflowId, Version version, String tenantId, String workspaceId,
                                    String projectId, Instant occurredAt) implements BusinessDomainEvent {
        @Override
        public String eventName() {
            return "workflow.published.v1";
        }
    }

    public record WorkflowArchived(String workflowId, String tenantId, String workspaceId, String projectId,
                                   Instant occurredAt) implements BusinessDomainEvent {
        @Override
        public String eventName() {
            return "workflow.archived.v1";
        }
    }

    public record WorkflowVersionCreated(String workflowId, Version version, String tenantId,
                                         String workspaceId, String projectId,
                                         Instant occurredAt) implements BusinessDomainEvent {
        @Override
        public String eventName() {
            return "workflow.version.created.v1";
        }
    }

    public record ExecutionStarted(String executionId, String workflowId, String tenantId, String workspaceId,
                                   String projectId, Instant occurredAt) implements BusinessDomainEvent {
        @Override
        public String eventName() {
            return "execution.started.v1";
        }
    }

    public record ExecutionCompleted(String executionId, ExecutionStatus status, String tenantId, String workspaceId,
                                     String projectId, Instant occurredAt) implements BusinessDomainEvent {
        @Override
        public String eventName() {
            return "execution.completed.v1";
        }
    }

    public record ExecutionFailed(String executionId, String reason, String tenantId, String workspaceId,
                                  String projectId, Instant occurredAt) implements BusinessDomainEvent {
        @Override
        public String eventName() {
            return "execution.failed.v1";
        }
    }

    public record ApprovalRequested(String approvalId, String executionId, String tenantId, String workspaceId,
                                    String projectId, Instant occurredAt) implements BusinessDomainEvent {
        @Override
        public String eventName() {
            return "approval.requested.v1";
        }
    }

    public record ApprovalGranted(String approvalId, ApprovalStatus status, String tenantId, String workspaceId,
                                  String projectId, Instant occurredAt) implements BusinessDomainEvent {
        @Override
        public String eventName() {
            return "approval.granted.v1";
        }
    }

    public record ApprovalRejected(String approvalId, ApprovalStatus status, String tenantId, String workspaceId,
                                   String projectId, Instant occurredAt) implements BusinessDomainEvent {
        @Override
        public String eventName() {
            return "approval.rejected.v1";
        }
    }

    public record AgentRegistered(String agentId, String tenantId, String workspaceId, String projectId,
                                  Instant occurredAt) implements BusinessDomainEvent {
        @Override
        public String eventName() {
            return "agent.registered.v1";
        }
    }

    public record ToolRegistered(String toolId, String tenantId, String workspaceId, String projectId,
                                 Instant occurredAt) implements BusinessDomainEvent {
        @Override
        public String eventName() {
            return "tool.registered.v1";
        }
    }

    public record PluginInstalled(String pluginId, String tenantId, String workspaceId, String projectId,
                                  Instant occurredAt) implements BusinessDomainEvent {
        @Override
        public String eventName() {
            return "plugin.installed.v1";
        }
    }

    public record PolicyChanged(String policyId, String tenantId, String workspaceId, String projectId,
                                Instant occurredAt) implements BusinessDomainEvent {
        @Override
        public String eventName() {
            return "policy.changed.v1";
        }
    }

    public record WorkspaceCreated(String workspaceId, String tenantId, String projectId,
                                   Instant occurredAt) implements BusinessDomainEvent {
        @Override
        public String eventName() {
            return "workspace.created.v1";
        }
    }

    public record ProjectCreated(String projectId, String tenantId, String workspaceId,
                                 Instant occurredAt) implements BusinessDomainEvent {
        @Override
        public String eventName() {
            return "project.created.v1";
        }
    }

    public record PromptPublished(String promptId, Version version, String tenantId, String workspaceId,
                                  String projectId, Instant occurredAt) implements BusinessDomainEvent {
        @Override
        public String eventName() {
            return "prompt.published.v1";
        }
    }
}