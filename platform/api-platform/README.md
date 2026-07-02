# Enterprise API Platform

This module defines the provider-independent API entry layer for the orchestration platform.

Scope:
- REST controllers and DTO contracts
- GraphQL contract abstractions
- WebSocket event stream abstractions
- authentication and authorization contracts
- API versioning strategy contracts
- validation, mapping, error, pagination/filtering abstractions
- OpenAPI and SDK generation contracts
- integration ports for all runtime modules

Out of scope:
- persistence implementations
- JWT, OAuth, OIDC provider implementations
- OpenAPI server generation
- frontend
