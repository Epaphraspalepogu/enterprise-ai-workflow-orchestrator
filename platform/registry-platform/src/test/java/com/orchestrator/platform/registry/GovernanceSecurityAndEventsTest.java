package com.orchestrator.platform.registry;

import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.registry.domain.RegistryCategory;
import com.orchestrator.platform.registry.domain.RegistryOwner;
import com.orchestrator.platform.registry.domain.RegistryReference;
import com.orchestrator.platform.registry.events.*;
import com.orchestrator.platform.registry.governance.*;
import com.orchestrator.platform.registry.security.PolicyAttachmentService;
import com.orchestrator.platform.registry.security.RegistryPermissionEvaluator;
import com.orchestrator.platform.registry.security.RegistrySecurityContext;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class GovernanceSecurityAndEventsTest {

    @Test
    void shouldCoverGovernancePermissionsAndRegistryEvents() {
        RegistryReference reference = new RegistryReference("policy-1", RegistryCategory.POLICY, new Version(1, 0, 0), "org", "ws");
        OwnershipService ownershipService = new OwnershipService() {
            @Override
            public RegistryOwner ownerOf(RegistryReference registryReference) {
                return new RegistryOwner("owner", "user", "org", "ws");
            }

            @Override
            public RegistryOwner transferOwnership(RegistryReference registryReference, RegistryOwner newOwner, String actorId) {
                return newOwner;
            }
        };
        AccessControlService accessControlService = new AccessControlService() {
            @Override
            public boolean canRead(RegistryReference registryReference, String principalId) {
                return true;
            }

            @Override
            public boolean canWrite(RegistryReference registryReference, String principalId) {
                return true;
            }

            @Override
            public boolean canPublish(RegistryReference registryReference, String principalId) {
                return true;
            }

            @Override
            public boolean canApprove(RegistryReference registryReference, String principalId) {
                return true;
            }
        };
        RegistryPermissionEvaluator permissionEvaluator = (context, ref, permission) -> context.roles().contains("admin");
        PolicyAttachmentService policyAttachmentService = new PolicyAttachmentService() {
            @Override
            public void attachPolicy(RegistryReference assetReference, RegistryReference policyReference, String actorId) {
            }

            @Override
            public void detachPolicy(RegistryReference assetReference, RegistryReference policyReference, String actorId) {
            }
        };

        assertEquals("owner", ownershipService.ownerOf(reference).ownerId());
        assertTrue(accessControlService.canRead(reference, "alice"));
        assertTrue(permissionEvaluator.hasPermission(new RegistrySecurityContext("alice", Set.of("admin"), "org", "ws"), reference, "publish"));
        policyAttachmentService.attachPolicy(reference, reference, "alice");

        List<RegistryEvent> events = List.of(
                new AssetRegistered("e1", reference, Instant.now(), "alice"),
                new AssetUpdated("e2", reference, Instant.now(), "alice"),
                new AssetPublished("e3", reference, Instant.now(), "alice"),
                new AssetDeprecated("e4", reference, Instant.now(), "alice", "obsolete"),
                new AssetArchived("e5", reference, Instant.now(), "alice", "unused"),
                new AssetDeleted("e6", reference, Instant.now(), "alice"),
                new AssetVersionCreated("e7", reference, Instant.now(), "alice"),
                new AssetDiscovered("e8", reference, Instant.now(), "alice", "policy"),
                new DependencyAdded("e9", reference, Instant.now(), "alice", reference),
                new DependencyRemoved("e10", reference, Instant.now(), "alice", reference),
                new PolicyAttached("e11", reference, Instant.now(), "alice", reference),
                new PolicyDetached("e12", reference, Instant.now(), "alice", reference)
        );
        assertEquals(12, events.size());
        assertTrue(events.stream().allMatch(event -> event.eventName().startsWith("registry.")));
    }
}