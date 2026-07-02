# Distributed Execution Platform

This module defines infrastructure-agnostic contracts for distributed workflow execution.

Scope:
- execution coordinator, dispatch, scheduling, worker lifecycle, and load balancing abstractions
- provider-independent messaging contracts
- durable checkpoint, recovery, and state contracts
- event model and observability telemetry interfaces
- registry platform integration contracts for discovery and policy resolution

Out of scope:
- Kafka, RabbitMQ, Pulsar, NATS, SQS clients
- Temporal SDK
- Redis
- Kubernetes runtime integration
- REST APIs and UI
