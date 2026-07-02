package com.orchestrator.app.server.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class DemoDataStore {

    private final List<ApiResourceDto> workflows = new CopyOnWriteArrayList<>();
    private final List<ApiResourceDto> prompts = new CopyOnWriteArrayList<>();
    private final List<ApiResourceDto> agents = new CopyOnWriteArrayList<>();
    private final List<ApiResourceDto> tools = new CopyOnWriteArrayList<>();
    private final List<ApiResourceDto> knowledge = new CopyOnWriteArrayList<>();
    private final List<ApiResourceDto> registry = new CopyOnWriteArrayList<>();
    private final List<ApiResourceDto> schedules = new CopyOnWriteArrayList<>();
    private final Map<String, ApiResourceDto> executions = new ConcurrentHashMap<>();
    private final Map<String, List<ApiResourceDto>> executionHistory = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1000);

    public DemoDataStore() {
        seed();
    }

    public List<ApiResourceDto> workflows() {
        return List.copyOf(workflows);
    }

    public List<ApiResourceDto> prompts() {
        return List.copyOf(prompts);
    }

    public List<ApiResourceDto> agents() {
        return List.copyOf(agents);
    }

    public List<ApiResourceDto> tools() {
        return List.copyOf(tools);
    }

    public List<ApiResourceDto> knowledge() {
        return List.copyOf(knowledge);
    }

    public List<ApiResourceDto> registry() {
        return List.copyOf(registry);
    }

    public List<ApiResourceDto> schedules() {
        return List.copyOf(schedules);
    }

    public List<ApiResourceDto> executions() {
        return new ArrayList<>(executions.values());
    }

    public ApiResourceDto execution(String executionId) {
        return executions.get(executionId);
    }

    public List<ApiResourceDto> history(String executionId) {
        return List.copyOf(executionHistory.getOrDefault(executionId, List.of()));
    }

    public synchronized ApiResourceDto executeWorkflow(String workflowId, Map<String, Object> inputs) {
        String executionId = "exec-" + sequence.incrementAndGet();
        Instant startedAt = Instant.now();

        List<ApiResourceDto> steps = List.of(
                step("start", "COMPLETED", Map.of("step", "start", "workflowId", workflowId)),
                step("prompt", "COMPLETED", Map.of("step", "prompt", "promptId", "prompt-rc1-greeting")),
                step("agent", "COMPLETED", Map.of("step", "agent", "agentId", "agent-rc1-assistant")),
                step("tool", "COMPLETED", Map.of("step", "tool", "toolId", "tool-rc1-mock-http")),
                step("end", "COMPLETED", Map.of("step", "end", "result", "Workflow finished successfully"))
        );

        executionHistory.put(executionId, steps);

        ApiResourceDto execution = new ApiResourceDto(
                executionId,
                "RC1 Demo Execution",
                "COMPLETED",
                "1.0.0",
                Instant.now(),
                new LinkedHashMap<>(Map.of(
                        "executionId", executionId,
                        "workflowId", workflowId,
                        "status", "COMPLETED",
                        "startedAt", startedAt.toString(),
                        "durationMs", 1200,
                        "inputs", inputs
                ))
        );

        executions.put(executionId, execution);
        return execution;
    }

    private static ApiResourceDto step(String name, String status, Map<String, Object> attributes) {
        return new ApiResourceDto(
                "step-" + name,
                name,
                status,
                "1.0.0",
                Instant.now(),
                attributes
        );
    }

    private void seed() {
        workflows.add(new ApiResourceDto(
                "wf-rc1-demo",
                "RC1 Start-Prompt-Agent-Tool-End",
                "PUBLISHED",
                "1.0.0",
                Instant.now(),
                new LinkedHashMap<>(Map.of(
                        "workflowId", "wf-rc1-demo",
                        "name", "RC1 Start-Prompt-Agent-Tool-End",
                        "owner", "platform-team",
                        "status", "PUBLISHED",
                        "version", "1.0.0",
                        "tags", List.of("demo", "rc1", "e2e")
                ))
        ));

        prompts.add(new ApiResourceDto(
                "prompt-rc1-greeting",
                "Greeting Prompt",
                "PUBLISHED",
                "1.0.0",
                Instant.now(),
                new LinkedHashMap<>(Map.of(
                        "promptId", "prompt-rc1-greeting",
                        "name", "Greeting Prompt",
                        "version", "1.0.0",
                        "status", "PUBLISHED",
                        "content", "Generate a short and polite response for {{user}}."
                ))
        ));

        agents.add(new ApiResourceDto(
                "agent-rc1-assistant",
                "RC1 Assistant",
                "PUBLISHED",
                "1.0.0",
                Instant.now(),
                new LinkedHashMap<>(Map.of(
                        "agentId", "agent-rc1-assistant",
                        "name", "RC1 Assistant",
                        "model", "gpt-4o-mini",
                        "promptId", "prompt-rc1-greeting",
                        "status", "PUBLISHED"
                ))
        ));

        tools.add(new ApiResourceDto(
                "tool-rc1-mock-http",
                "Mock HTTP Tool",
                "PUBLISHED",
                "1.0.0",
                Instant.now(),
                new LinkedHashMap<>(Map.of(
                        "toolId", "tool-rc1-mock-http",
                        "name", "Mock HTTP Tool",
                        "provider", "internal",
                        "capability", "http.request",
                        "status", "PUBLISHED"
                ))
        ));

        knowledge.add(new ApiResourceDto(
                "kb-rc1",
                "RC1 Knowledge Base",
                "READY",
                "1.0.0",
                Instant.now(),
                new LinkedHashMap<>(Map.of(
                        "collectionId", "kb-rc1",
                        "name", "RC1 Knowledge Base",
                        "chunks", 128,
                        "status", "READY"
                ))
        ));

        registry.add(new ApiResourceDto(
                "reg-rc1-agent",
                "Agent Registry Entry",
                "PUBLISHED",
                "1.0.0",
                Instant.now(),
                new LinkedHashMap<>(Map.of(
                        "componentId", "reg-rc1-agent",
                        "type", "agent",
                        "name", "RC1 Assistant",
                        "version", "1.0.0",
                        "owner", "platform-team",
                        "status", "PUBLISHED"
                ))
        ));

        schedules.add(new ApiResourceDto(
                "sch-rc1-daily",
                "Daily RC1 Demo",
                "ENABLED",
                "1.0.0",
                Instant.now(),
                new LinkedHashMap<>(Map.of(
                        "scheduleId", "sch-rc1-daily",
                        "name", "Daily RC1 Demo",
                        "cron", "0 0 9 * * *",
                        "enabled", true
                ))
        ));

        executeWorkflow("wf-rc1-demo", Map.of("user", "demo"));
    }
}
