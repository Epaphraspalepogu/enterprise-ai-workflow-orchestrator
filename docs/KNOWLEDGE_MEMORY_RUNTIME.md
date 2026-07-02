# Knowledge & Memory Runtime

## 1. Purpose
The Knowledge & Memory Runtime provides a unified, provider-independent runtime abstraction for contextual memory, semantic retrieval, knowledge lookup, vector search contracts, and context assembly for AI execution.

It is responsible for managing:
- conversation memory
- workflow memory
- session memory
- working memory
- long-term memory
- semantic memory
- enterprise knowledge retrieval
- document retrieval
- context assembly

Location:
- platform/knowledge-memory-runtime

## 2. Scope
Included:
- memory and knowledge runtime domain models
- lifecycle validation for memory operations
- retrieval pipeline with replaceable stages
- context builder for agent consumption
- chunking strategy abstractions
- ranking strategy abstractions
- embedding provider abstractions
- vector store abstractions
- policy framework
- observability interfaces
- agent runtime bridges
- execution engine pluggable node executors for memory and knowledge nodes

Excluded:
- vector database implementations
- embedding provider implementations
- Azure AI Search integration
- Elasticsearch integration
- Pinecone integration
- Redis integration
- PostgreSQL integration
- REST APIs
- persistence adapters

## 3. Architecture
Package structure:
- domain.model: memory and knowledge domain runtime types
- domain.lifecycle: lifecycle validation
- runtime: runtime orchestration and default stage implementations
- memory: memory provider contracts
- providers: knowledge provider contracts
- retrieval: retrieval pipeline stages and pipeline
- context: context request, runtime context, builder
- ranking: ranking strategy abstractions
- chunking: chunking strategy abstractions
- embedding: embedding provider contracts
- indexing: vector store and search contracts
- policies: composable policy engine
- observability: telemetry contracts
- integration.agent: bridges for agent runtime memory/context integration
- execution: execution-engine node executors and result mapping

## 4. Memory Model
Runtime types include:
- ConversationMemory
- WorkflowMemory
- SessionMemory
- WorkingMemory
- LongTermMemory
- SemanticMemory
- MemoryEntry
- MemorySnapshot
- MemoryContext
- MemoryStatistics
- MemoryPolicy

Lifecycle support:
- create
- read
- update
- delete
- archive
- snapshot
- restore
- compress
- expire

Lifecycle validation is enforced by MemoryLifecycleValidator.

## 5. Knowledge Model
Knowledge types include:
- KnowledgeSource
- KnowledgeCollection
- Document
- Chunk
- Metadata
- Tags
- Categories
- IndexDefinition
- SearchResult
- RetrievalContext

## 6. Retrieval Pipeline
Pipeline stages:
1. Context Request
2. Memory Retrieval
3. Knowledge Retrieval
4. Semantic Ranking
5. Context Compression
6. Deduplication
7. Context Assembly
8. Policy Evaluation
9. Output Context

Default pipeline:
- DefaultRetrievalPipeline

```mermaid
flowchart TD
    A[ContextRequest] --> B[MemoryRetrievalStage]
    B --> C[KnowledgeRetrievalStage]
    C --> D[SemanticRankingStage]
    D --> E[ContextCompressionStage]
    E --> F[DeduplicationStage]
    F --> G[ContextAssemblyStage]
    G --> H[PolicyEvaluationStage]
    H --> I[RuntimeContext]
```

Every stage is replaceable.

## 7. Context Builder
Context builder support includes:
- Memory Context
- Retrieval Context
- Tool Context
- Workflow Context
- User Context
- System Context

Key contracts:
- ContextRequest
- RuntimeContext
- ContextBuilder
- DefaultContextBuilder

The Agent Runtime consumes this through interface bridges.

## 8. Embedding Framework
Contracts:
- EmbeddingProvider
- EmbeddingModel
- EmbeddingRequest
- EmbeddingResponse
- EmbeddingMetadata
- EmbeddingConfiguration

Future providers may include:
- Azure OpenAI
- OpenAI
- Cohere
- Voyage AI
- Local embedding models

No provider implementation is included.

## 9. Vector Store Abstractions
Contracts:
- VectorStore
- VectorIndex
- VectorCollection
- VectorQuery
- VectorResult
- SimilaritySearch
- HybridSearch

Future implementations may include:
- Azure AI Search
- Pinecone
- Qdrant
- Weaviate
- Elasticsearch
- Milvus

No implementation is included.

## 10. Chunking Framework
Strategy abstractions:
- FixedSizeChunkingStrategy
- RecursiveChunkingStrategy
- SemanticChunkingStrategy
- MarkdownChunkingStrategy
- CodeChunkingStrategy
- HtmlChunkingStrategy
- PdfChunkingStrategy
- CustomChunkingStrategy

## 11. Ranking Framework
Ranking abstractions:
- SimilarityRanking
- HybridRanking
- MetadataRanking
- TimeBasedRanking
- PersonalizationRanking

## 12. Policy Framework
Composable policy engine:
- RuntimePolicy
- PolicyContext
- PolicyDecision
- CompositePolicyEngine

Policy categories:
- RetentionPolicy
- CostPolicy
- RetrievalPolicy
- CompressionPolicy
- PrivacyPolicy
- AccessPolicy

## 13. Observability
Telemetry contracts:
- RetrievalLatencyTelemetry
- SearchAccuracyTelemetry
- CacheHitRatioTelemetry
- TokenSavingsTelemetry
- ContextSizeTelemetry
- CompressionRatioTelemetry
- EmbeddingUsageTelemetry
- SearchPerformanceTelemetry

## 14. Agent Runtime Integration
Interface-only bridges:
- AgentMemoryProviderBridge
- AgentContextBuilderBridge

Supported integration points:
- MemoryProvider implementation contracts
- ContextBuilder integration
- retrieval pipeline integration

No tight coupling to agent-runtime internals is introduced.

## 15. Execution Engine Integration
Execution engine integration is pluggable only.

Implemented executors:
- MemoryNodeExecutor
- KnowledgeNodeExecutor

Additional runtime contract:
- RetrievalNodeExecutor
  This is provided as a future-compatible executor contract for retrieval-oriented nodes without modifying the stable core node taxonomy.

Other integration points:
- ExecutionContextMapper
- NodeResultMapper
- KnowledgeMemoryEventPublisher
- ExecutorRegistration

```mermaid
sequenceDiagram
    participant Engine as WorkflowExecutionEngine
    participant Registry as NodeExecutorRegistry
    participant Executor as MemoryNodeExecutor / KnowledgeNodeExecutor
    participant Runtime as KnowledgeMemoryRuntime
    participant Pipeline as DefaultRetrievalPipeline

    Engine->>Registry: resolve(node)
    Registry-->>Engine: matching executor
    Engine->>Executor: execute(node, executionContext)
    Executor->>Runtime: buildContext(contextRequest)
    Runtime->>Pipeline: retrieve(contextRequest)
    Pipeline-->>Runtime: RuntimeContext
    Runtime-->>Executor: RuntimeContext
    Executor-->>Engine: NodeExecutionResult
```

## 16. Class Diagram
```mermaid
classDiagram
    class KnowledgeMemoryRuntime {
      <<interface>>
      +buildContext(request)
    }
    class DefaultKnowledgeMemoryRuntime
    class RetrievalPipeline {
      <<interface>>
      +retrieve(request)
    }
    class DefaultRetrievalPipeline
    class ContextBuilder {
      <<interface>>
      +build(request, memoryContext, retrievalContext)
    }
    class DefaultContextBuilder
    class MemoryProvider {
      <<interface>>
      +retrieve(request)
      +update(request)
    }
    class KnowledgeProvider {
      <<interface>>
      +retrieve(query)
    }

    KnowledgeMemoryRuntime <|.. DefaultKnowledgeMemoryRuntime
    RetrievalPipeline <|.. DefaultRetrievalPipeline
    ContextBuilder <|.. DefaultContextBuilder
    DefaultKnowledgeMemoryRuntime --> RetrievalPipeline
    DefaultRetrievalPipeline --> ContextBuilder
    DefaultRetrievalPipeline --> MemoryProvider
    DefaultRetrievalPipeline --> KnowledgeProvider
```

## 17. Testing Coverage
Current tests cover:
- memory lifecycle validation
- retrieval pipeline stage sequencing
- context builder behavior
- ranking and chunking contracts
- policy composition
- embedding abstraction contracts
- vector store abstraction contracts
- runtime delegation
- agent integration bridges
- execution engine integration

## 18. Future Extension Points
Planned future integrations:
- vector database adapters
- embedding provider adapters
- richer compression strategies
- semantic and hybrid ranking implementations
- advanced context budgeting
- enterprise knowledge indexing pipelines
