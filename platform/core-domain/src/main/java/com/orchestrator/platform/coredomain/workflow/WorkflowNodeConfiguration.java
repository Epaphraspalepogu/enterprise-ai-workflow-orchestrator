package com.orchestrator.platform.coredomain.workflow;

import com.orchestrator.platform.coredomain.valueobject.AgentReference;
import com.orchestrator.platform.coredomain.valueobject.Expression;
import com.orchestrator.platform.coredomain.valueobject.KnowledgeSourceReference;
import com.orchestrator.platform.coredomain.valueobject.PromptReference;
import com.orchestrator.platform.coredomain.valueobject.RetryPolicy;
import com.orchestrator.platform.coredomain.valueobject.SecretReference;
import com.orchestrator.platform.coredomain.valueobject.Timeout;
import com.orchestrator.platform.coredomain.valueobject.ToolReference;

import java.time.Duration;
import java.util.List;

public sealed interface WorkflowNodeConfiguration permits
        WorkflowNodeConfiguration.AgentNodeConfiguration,
        WorkflowNodeConfiguration.ToolNodeConfiguration,
        WorkflowNodeConfiguration.PromptNodeConfiguration,
        WorkflowNodeConfiguration.ConditionNodeConfiguration,
        WorkflowNodeConfiguration.LoopNodeConfiguration,
        WorkflowNodeConfiguration.ParallelNodeConfiguration,
        WorkflowNodeConfiguration.ApprovalNodeConfiguration,
        WorkflowNodeConfiguration.MemoryNodeConfiguration,
        WorkflowNodeConfiguration.KnowledgeNodeConfiguration,
        WorkflowNodeConfiguration.DatabaseNodeConfiguration,
        WorkflowNodeConfiguration.ApiNodeConfiguration,
        WorkflowNodeConfiguration.WebhookNodeConfiguration,
        WorkflowNodeConfiguration.DelayNodeConfiguration,
        WorkflowNodeConfiguration.StartNodeConfiguration,
        WorkflowNodeConfiguration.EndNodeConfiguration {

    record AgentNodeConfiguration(AgentReference agent, PromptReference prompt, RetryPolicy retryPolicy,
                                  Timeout timeout) implements WorkflowNodeConfiguration {
    }

    record ToolNodeConfiguration(ToolReference tool, SecretReference secretReference, RetryPolicy retryPolicy,
                                 Timeout timeout) implements WorkflowNodeConfiguration {
    }

    record PromptNodeConfiguration(PromptReference prompt) implements WorkflowNodeConfiguration {
    }

    record ConditionNodeConfiguration(Expression expression) implements WorkflowNodeConfiguration {
    }

    record LoopNodeConfiguration(Expression whileExpression, int maxIterations) implements WorkflowNodeConfiguration {
        public LoopNodeConfiguration {
            if (maxIterations < 1) {
                throw new IllegalArgumentException("maxIterations must be at least 1");
            }
        }
    }

    record ParallelNodeConfiguration(int branches) implements WorkflowNodeConfiguration {
        public ParallelNodeConfiguration {
            if (branches < 2) {
                throw new IllegalArgumentException("parallel branches must be at least 2");
            }
        }
    }

    record ApprovalNodeConfiguration(List<String> reviewerIds, Duration expiresAfter) implements WorkflowNodeConfiguration {
        public ApprovalNodeConfiguration {
            if (reviewerIds == null || reviewerIds.isEmpty()) {
                throw new IllegalArgumentException("reviewers must not be empty");
            }
        }
    }

    record MemoryNodeConfiguration(String memoryProviderId) implements WorkflowNodeConfiguration {
    }

    record KnowledgeNodeConfiguration(KnowledgeSourceReference sourceReference) implements WorkflowNodeConfiguration {
    }

    record DatabaseNodeConfiguration(String queryTemplate, SecretReference credentialReference)
            implements WorkflowNodeConfiguration {
    }

    record ApiNodeConfiguration(String method, String url, SecretReference authReference)
            implements WorkflowNodeConfiguration {
    }

    record WebhookNodeConfiguration(String endpoint) implements WorkflowNodeConfiguration {
    }

    record DelayNodeConfiguration(Duration delay) implements WorkflowNodeConfiguration {
    }

    record StartNodeConfiguration() implements WorkflowNodeConfiguration {
    }

    record EndNodeConfiguration() implements WorkflowNodeConfiguration {
    }
}