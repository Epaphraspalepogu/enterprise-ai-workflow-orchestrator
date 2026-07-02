# Memory Architecture

## 1. Purpose
Define memory and context handling across workflow design and runtime execution, covering short-term state, long-term semantic memory, and retention-compliant storage.

## 2. Memory Design Goals
- Provide relevant context for workflow and agent steps
- Preserve deterministic execution state separately from semantic context
- Support retention, purge, and compliance controls
- Optimize retrieval latency and cost

## 3. Memory Types
| Memory Type | Scope | Persistence | Primary Use |
|---|---|---|---|
| Execution State Memory | execution | relational durable | State machine checkpoints and variables |
| Workflow Working Memory | workflow run | relational plus cache | Shared context between steps |
| Project Semantic Memory | project | vector plus object store | Long-term retrieval and grounding |
| Conversation Memory | session or interaction | relational plus vector | Multi-turn contextual continuity |
| Policy and Audit Context | workspace/project | relational immutable | Governance evidence |

## 4. Memory Layered Architecture
```mermaid
flowchart TB
    subgraph Access Layer
      MA[Memory API]
      MP[Memory Policy Guard]
    end

    subgraph Processing Layer
      CC[Context Composer]
      CM[Compression and Summarization]
      RI[Retrieval Indexer]
    end

    subgraph Storage Layer
      RDB[(Relational Store)]
      VDB[(Vector Store)]
      OBJ[(Object Storage)]
      CACHE[(Redis Cache)]
    end

    MA --> MP
    MP --> CC
    CC --> CM
    CC --> RI
    RI --> VDB
    CC --> RDB
    CM --> OBJ
    MA --> CACHE
```

## 5. Context Composition Pipeline
1. Identify memory scope policy for current step
2. Retrieve deterministic execution state from relational store
3. Retrieve relevant semantic context from vector store
4. Apply policy filters for data sensitivity and tenant isolation
5. Apply token budget and compression strategy
6. Produce context envelope for agent or tool step

## 6. Context Compression Strategy
Compression levels:
- None for low-volume contexts
- Summarized for medium contexts
- Hierarchical summarization for high-volume long-running workflows

Controls:
- Preserve source provenance metadata after compression
- Enforce maximum token budget per step class
- Persist compression artifacts for replay explainability

## 7. Checkpointing
Checkpoint contents:
- variable values
- completed step ids
- pending joins, timers, approvals
- memory pointers and retrieval references

Checkpoint rules:
- Write checkpoint at major state transitions
- Verify checkpoint checksum integrity
- Include schema version to support future migration

## 8. Long-Term Memory and Semantic Indexing
- Embedding generation pipeline stores vectors by tenant and project
- Semantic partitions enforce strict tenant boundaries
- Re-indexing jobs support source updates and retention expiry
- Retrieval includes source freshness, confidence, and policy tags

## 9. Cache Hierarchy
- L1: in-process request cache for repeated lookups in single execution turn
- L2: Redis cache for hot memory reads
- Source of truth: relational and vector stores

Cache policies:
- short TTL for mutable execution context
- event-based invalidation on memory update events

## 10. Retention and Compliance
- Retention policy levels by workspace, project, and memory class
- PII-tagged artifacts can require shorter retention and stricter access controls
- Purge workflow produces auditable deletion events
- Legal hold mode can block purge for specified scopes

## 11. Failure Scenarios and Mitigation
| Scenario | Impact | Mitigation |
|---|---|---|
| Vector store outage | degraded retrieval quality | fallback to relational summaries and cached context |
| Cache inconsistency | stale context | strict TTL and event invalidation |
| Compression failure | oversized context payload | fallback truncation with warning event |
| Retention policy misconfiguration | compliance risk | policy simulation and approval gate for policy changes |

## 12. Future Enhancements
- Memory quality scoring and drift alerts
- Multi-modal memory support for images and documents
- Learned retrieval optimization by use-case profile
