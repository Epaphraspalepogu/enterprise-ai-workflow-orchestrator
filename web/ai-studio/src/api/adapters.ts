import type {
  AgentApi,
  AgentAsset,
  ApiClients,
  DashboardSummary,
  DashboardApi,
  ExecutionSummary,
  ExecutionApi,
  KnowledgeAsset,
  KnowledgeApi,
  MetricPoint,
  MonitoringApi,
  Paginated,
  PromptAsset,
  PromptApi,
  RegistryAsset,
  RegistryApi,
  ScheduleItem,
  SchedulerApi,
  ToolAsset,
  ToolApi,
  WorkflowApi,
  WorkflowSummary
} from "@/api/contracts";
import type { HttpClient } from "@/api/httpClient";

interface ApiResourceDto {
  id: string;
  name: string;
  status: string;
  version: string;
  updatedAt: string;
  attributes?: Record<string, unknown>;
}

interface ApiEnvelope<T> {
  data: T;
}

function unwrap<T>(envelope: ApiEnvelope<T> | T): T {
  return (envelope as ApiEnvelope<T>).data ?? (envelope as T);
}

function mapPage<T>(page: Paginated<ApiResourceDto>, mapper: (item: ApiResourceDto) => T): Paginated<T> {
  return {
    items: page.items.map(mapper),
    totalEstimated: page.totalEstimated,
    nextPageToken: page.nextPageToken
  };
}

function asNumber(value: unknown, fallback = 0): number {
  return typeof value === "number" ? value : fallback;
}

function asString(value: unknown, fallback = ""): string {
  return typeof value === "string" ? value : fallback;
}

function asStringArray(value: unknown): string[] {
  return Array.isArray(value) ? value.filter((item): item is string => typeof item === "string") : [];
}

function field(item: ApiResourceDto, key: string): unknown {
  return item.attributes?.[key] ?? (item as unknown as Record<string, unknown>)[key];
}

export function createApiClients(client: HttpClient): ApiClients {
  const workflow: WorkflowApi = {
    async list(): Promise<Paginated<WorkflowSummary>> {
      const page = unwrap(await client.get<Paginated<ApiResourceDto> | ApiEnvelope<Paginated<ApiResourceDto>>>("/api/v1/workflows"));
      return mapPage(page, (item) => ({
        workflowId: asString(field(item, "workflowId"), item.id),
        name: asString(field(item, "name"), item.name),
        owner: asString(field(item, "owner"), "platform-team"),
        status: asString(field(item, "status"), item.status),
        version: asString(field(item, "version"), item.version),
        tags: asStringArray(field(item, "tags"))
      }));
    }
  };

  const execution: ExecutionApi = {
    async list(): Promise<Paginated<ExecutionSummary>> {
      const page = unwrap(await client.get<Paginated<ApiResourceDto> | ApiEnvelope<Paginated<ApiResourceDto>>>("/api/v1/executions"));
      return mapPage(page, (item) => ({
        executionId: asString(field(item, "executionId"), item.id),
        workflowId: asString(field(item, "workflowId"), "wf-unknown"),
        status: asString(field(item, "status"), item.status),
        startedAt: asString(field(item, "startedAt"), item.updatedAt),
        durationMs: asNumber(field(item, "durationMs"), 0)
      }));
    }
  };

  const prompt: PromptApi = {
    async list(): Promise<Paginated<PromptAsset>> {
      const page = unwrap(await client.get<Paginated<ApiResourceDto> | ApiEnvelope<Paginated<ApiResourceDto>>>("/api/v1/prompts"));
      return mapPage(page, (item) => ({
        promptId: asString(field(item, "promptId"), item.id),
        name: asString(field(item, "name"), item.name),
        version: asString(field(item, "version"), item.version),
        status: asString(field(item, "status"), item.status),
        content: asString(field(item, "content"), "")
      }));
    }
  };

  const agent: AgentApi = {
    async list(): Promise<Paginated<AgentAsset>> {
      const page = unwrap(await client.get<Paginated<ApiResourceDto> | ApiEnvelope<Paginated<ApiResourceDto>>>("/api/v1/agents"));
      return mapPage(page, (item) => ({
        agentId: asString(field(item, "agentId"), item.id),
        name: asString(field(item, "name"), item.name),
        model: asString(field(item, "model"), "unknown"),
        promptId: asString(field(item, "promptId"), ""),
        status: asString(field(item, "status"), item.status)
      }));
    }
  };

  const tool: ToolApi = {
    async list(): Promise<Paginated<ToolAsset>> {
      const page = unwrap(await client.get<Paginated<ApiResourceDto> | ApiEnvelope<Paginated<ApiResourceDto>>>("/api/v1/tools"));
      return mapPage(page, (item) => ({
        toolId: asString(field(item, "toolId"), item.id),
        name: asString(field(item, "name"), item.name),
        provider: asString(field(item, "provider"), "unknown"),
        capability: asString(field(item, "capability"), "general"),
        status: asString(field(item, "status"), item.status)
      }));
    }
  };

  const knowledge: KnowledgeApi = {
    async list(): Promise<Paginated<KnowledgeAsset>> {
      const page = unwrap(await client.get<Paginated<ApiResourceDto> | ApiEnvelope<Paginated<ApiResourceDto>>>("/api/v1/knowledge"));
      return mapPage(page, (item) => ({
        collectionId: asString(field(item, "collectionId"), item.id),
        name: asString(field(item, "name"), item.name),
        chunks: asNumber(field(item, "chunks"), 0),
        status: asString(field(item, "status"), item.status)
      }));
    }
  };

  const registry: RegistryApi = {
    async list(): Promise<Paginated<RegistryAsset>> {
      const page = unwrap(await client.get<Paginated<ApiResourceDto> | ApiEnvelope<Paginated<ApiResourceDto>>>("/api/v1/registry/search?query=*"));
      return mapPage(page, (item) => ({
        componentId: asString(field(item, "componentId"), item.id),
        type: asString(field(item, "type"), "unknown"),
        name: asString(field(item, "name"), item.name),
        version: asString(field(item, "version"), item.version),
        owner: asString(field(item, "owner"), "platform-team"),
        status: asString(field(item, "status"), item.status)
      }));
    }
  };

  const scheduler: SchedulerApi = {
    async list(): Promise<Paginated<ScheduleItem>> {
      const page = unwrap(await client.get<Paginated<ApiResourceDto> | ApiEnvelope<Paginated<ApiResourceDto>>>("/api/v1/scheduler"));
      return mapPage(page, (item) => ({
        scheduleId: asString(field(item, "scheduleId"), item.id),
        name: asString(field(item, "name"), item.name),
        cron: asString(field(item, "cron"), "0 0 * * * *"),
        enabled: Boolean(field(item, "enabled"))
      }));
    }
  };

  const monitoring: MonitoringApi = {
    async metrics(): Promise<MetricPoint[]> {
      const page = unwrap(await client.get<Paginated<ApiResourceDto> | ApiEnvelope<Paginated<ApiResourceDto>>>("/api/v1/monitoring/metrics"));
      return page.items.map((item) => ({
        name: asString(field(item, "name"), item.name),
        value: asNumber(field(item, "value"), 0),
        timestamp: asString(field(item, "timestamp"), item.updatedAt)
      }));
    }
  };

  const dashboard: DashboardApi = {
    async summary(): Promise<DashboardSummary> {
      const payload = unwrap(await client.get<ApiResourceDto | ApiEnvelope<ApiResourceDto>>("/api/v1/admin/platform"));
      return {
        runningExecutions: asNumber(field(payload, "runningExecutions"), 0),
        workflowCount: asNumber(field(payload, "workflowCount"), 0),
        failureRate: asNumber(field(payload, "failureRate"), 0),
        tokenUsage: asNumber(field(payload, "tokenUsage"), 0),
        estimatedCost: asNumber(field(payload, "estimatedCost"), 0)
      };
    }
  };

  return { workflow, execution, prompt, agent, tool, knowledge, registry, scheduler, monitoring, dashboard };
}
