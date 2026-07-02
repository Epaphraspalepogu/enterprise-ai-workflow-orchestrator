export interface Paginated<T> {
  items: T[];
  totalEstimated: number;
  nextPageToken?: string;
}

export interface WorkflowSummary {
  workflowId: string;
  name: string;
  owner: string;
  status: string;
  version: string;
  tags: string[];
}

export interface ExecutionSummary {
  executionId: string;
  workflowId: string;
  status: string;
  startedAt: string;
  durationMs: number;
}

export interface PromptAsset {
  promptId: string;
  name: string;
  version: string;
  status: string;
  content: string;
}

export interface AgentAsset {
  agentId: string;
  name: string;
  model: string;
  promptId: string;
  status: string;
}

export interface ToolAsset {
  toolId: string;
  name: string;
  provider: string;
  capability: string;
  status: string;
}

export interface KnowledgeAsset {
  collectionId: string;
  name: string;
  chunks: number;
  status: string;
}

export interface RegistryAsset {
  componentId: string;
  type: string;
  name: string;
  version: string;
  owner: string;
  status: string;
}

export interface ScheduleItem {
  scheduleId: string;
  name: string;
  cron: string;
  enabled: boolean;
}

export interface MetricPoint {
  name: string;
  value: number;
  timestamp: string;
}

export interface DashboardSummary {
  runningExecutions: number;
  workflowCount: number;
  failureRate: number;
  tokenUsage: number;
  estimatedCost: number;
}

export interface WorkflowApi {
  list(): Promise<Paginated<WorkflowSummary>>;
}

export interface ExecutionApi {
  list(): Promise<Paginated<ExecutionSummary>>;
}

export interface PromptApi {
  list(): Promise<Paginated<PromptAsset>>;
}

export interface AgentApi {
  list(): Promise<Paginated<AgentAsset>>;
}

export interface ToolApi {
  list(): Promise<Paginated<ToolAsset>>;
}

export interface KnowledgeApi {
  list(): Promise<Paginated<KnowledgeAsset>>;
}

export interface RegistryApi {
  list(): Promise<Paginated<RegistryAsset>>;
}

export interface SchedulerApi {
  list(): Promise<Paginated<ScheduleItem>>;
}

export interface MonitoringApi {
  metrics(): Promise<MetricPoint[]>;
}

export interface DashboardApi {
  summary(): Promise<DashboardSummary>;
}

export interface ApiClients {
  workflow: WorkflowApi;
  execution: ExecutionApi;
  prompt: PromptApi;
  agent: AgentApi;
  tool: ToolApi;
  knowledge: KnowledgeApi;
  registry: RegistryApi;
  scheduler: SchedulerApi;
  monitoring: MonitoringApi;
  dashboard: DashboardApi;
}
