package com.orchestrator.platform.registry;

import com.orchestrator.platform.registry.integration.agent.AgentRuntimeAssetResolver;
import com.orchestrator.platform.registry.integration.execution.ExecutionEngineAssetResolver;
import com.orchestrator.platform.registry.integration.knowledge.KnowledgeRuntimeAssetResolver;
import com.orchestrator.platform.registry.integration.prompt.PromptRuntimeAssetResolver;
import com.orchestrator.platform.registry.integration.tool.ToolRuntimeAssetResolver;
import com.orchestrator.platform.registry.integration.workflow.WorkflowDefinitionAssetResolver;
import com.orchestrator.platform.registry.registry.agent.AgentRegistry;
import com.orchestrator.platform.registry.registry.knowledge.KnowledgeRegistry;
import com.orchestrator.platform.registry.registry.model.ModelRegistry;
import com.orchestrator.platform.registry.registry.plugin.PluginRegistry;
import com.orchestrator.platform.registry.registry.policy.PolicyRegistry;
import com.orchestrator.platform.registry.registry.prompt.PromptRegistry;
import com.orchestrator.platform.registry.registry.tool.ToolRegistry;
import com.orchestrator.platform.registry.registry.workflow.WorkflowRegistry;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertTrue;

class RegistryHierarchyAndIntegrationContractTest {

    @Test
    void shouldExposeAllRegistryHierarchyContracts() {
        assertHasMethods(AgentRegistry.class, Set.of("registerAgent", "updateAgent", "deprecateAgent", "publishAgent", "cloneAgent", "forkAgent", "searchAgents", "compareVersions", "rollbackAgent", "dependencyGraph", "discoverCapabilities"));
        assertHasMethods(ToolRegistry.class, Set.of("discoverByCapability", "isProviderSupported", "isCompatible"));
        assertHasMethods(PromptRegistry.class, Set.of("resolve", "listByCategory", "listByLibrary", "listPendingApprovals"));
        assertHasMethods(WorkflowRegistry.class, Set.of("exportDefinition", "importDefinition", "validate"));
        assertHasMethods(KnowledgeRegistry.class, Set.of("findByCollection", "findByEmbeddingModel"));
        assertHasMethods(ModelRegistry.class, Set.of("findByCapability", "findByProvider", "findByAvailability"));
        assertHasMethods(PluginRegistry.class, Set.of("install", "uninstall", "discoverMarketplaceExtensions"));
        assertHasMethods(PolicyRegistry.class, Set.of("findByScope"));
    }

    @Test
    void shouldExposeRuntimeIntegrationContracts() {
        assertHasMethods(AgentRuntimeAssetResolver.class, Set.of("resolveAgent", "resolvePrompt", "resolveTools", "resolveKnowledgeAssets"));
        assertHasMethods(ToolRuntimeAssetResolver.class, Set.of("resolveTool", "verifyCompatibility"));
        assertHasMethods(PromptRuntimeAssetResolver.class, Set.of("resolvePromptTemplate"));
        assertHasMethods(KnowledgeRuntimeAssetResolver.class, Set.of("resolveCollections"));
        assertHasMethods(WorkflowDefinitionAssetResolver.class, Set.of("resolveWorkflowTemplate"));
        assertHasMethods(ExecutionEngineAssetResolver.class, Set.of("resolveForNode"));
    }

    private static void assertHasMethods(Class<?> type, Set<String> requiredMethods) {
        Set<String> available = Arrays.stream(type.getMethods()).map(Method::getName).collect(java.util.stream.Collectors.toSet());
        assertTrue(available.containsAll(requiredMethods), () -> "missing methods in " + type.getSimpleName() + ": " + requiredMethods);
    }
}