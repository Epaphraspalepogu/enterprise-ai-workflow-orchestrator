package com.orchestrator.platform.coredomain;

import com.orchestrator.platform.coredomain.approval.ApprovalAggregate;
import com.orchestrator.platform.coredomain.environment.EnvironmentAggregate;
import com.orchestrator.platform.coredomain.environment.PromotionRule;
import com.orchestrator.platform.coredomain.plugin.PluginAggregate;
import com.orchestrator.platform.coredomain.plugin.PluginType;
import com.orchestrator.platform.coredomain.policy.PolicyAggregate;
import com.orchestrator.platform.coredomain.policy.PolicyType;
import com.orchestrator.platform.coredomain.valueobject.ApprovalStatus;
import com.orchestrator.platform.coredomain.valueobject.EnvironmentName;
import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.valueobject.Expression;
import com.orchestrator.platform.coredomain.valueobject.UserId;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.valueobject.WorkspaceId;
import com.orchestrator.platform.coredomain.workspace.WorkspaceAggregate;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ApprovalWorkspaceEnvironmentPolicyTest {

    @Test
    void approvalShouldMoveFromPendingToApproved() {
        ApprovalAggregate approval = new ApprovalAggregate(
                "apr_1",
                new ExecutionId("exe_1"),
                java.util.List.of(new UserId("reviewer")),
                Instant.now()
        );

        approval.approve(new UserId("reviewer"), "looks good", Instant.now());

        assertEquals(ApprovalStatus.APPROVED, approval.status());
    }

    @Test
    void approvalPolicyMustHaveReviewers() {
        assertThrows(IllegalStateException.class, () -> new PolicyAggregate(
                "pol_approval",
                PolicyType.APPROVAL,
                "Approval Policy",
                new Expression("risk > 10"),
                Set.of(),
                Instant.now()
        ));
    }

    @Test
    void environmentPromotionMustRespectRules() {
        EnvironmentAggregate environment = new EnvironmentAggregate(
                "env_dev",
                EnvironmentName.DEVELOPMENT,
                Set.of(new PromotionRule(EnvironmentName.DEVELOPMENT, EnvironmentName.TESTING, true)),
                Instant.now()
        );

        environment.validatePromotion(EnvironmentName.TESTING);
        assertThrows(IllegalStateException.class, () -> environment.validatePromotion(EnvironmentName.PRODUCTION));
    }

    @Test
    void pluginMustValidateBeforePublish() {
        PluginAggregate plugin = new PluginAggregate(
                "plug_1",
                new WorkspaceId("ws_1"),
                PluginType.TOOL_PLUGIN,
                Set.of("invoke", "auth"),
                new Version(1, 0, 0),
                Instant.now()
        );
        plugin.validate();
        plugin.approve();
        plugin.publish(Instant.now());
        assertEquals("PUBLISHED", plugin.lifecycleState().name());
    }

    @Test
    void workspaceShouldBeCreatable() {
        WorkspaceAggregate workspace = new WorkspaceAggregate(new WorkspaceId("ws_1"), new UserId("owner"), Instant.now());
        workspace.addPolicy("pol_1");
    }
}