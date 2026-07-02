# Contributing Guide

## 1. Purpose
Define standards for contributing to platform code, SDKs, plugins, documentation, and operational assets.

## 2. Contribution Principles
- align with approved architecture and implementation playbook
- keep changes focused and small
- preserve compatibility and stability
- prioritize testability and observability
- document intent and impact clearly

## 3. Repository Structure and Ownership
Top-level ownership:
- platform: core shared contracts and cross-cutting libraries
- services: service teams own runtime and control-plane domains
- sdk: DX team owns SDK interfaces and release lifecycle
- connectors: integration teams own connector plugins, security team co-approves
- docs: product, architecture, UX, DX, and operations documentation

Ownership rules:
- each module has an owner and backup owner
- cross-boundary changes require owner approvals from affected modules

## 4. Branch Strategy
- trunk-based development with short-lived branches
- branch naming convention by type and scope
  - feat or fix or chore or docs
  - scope identifier
  - short descriptor

Release branching:
- release branches only for stabilization windows
- hotfix branches only for critical production issues

## 5. Commit Conventions
Commit format:
- type scope summary

Recommended types:
- feat
- fix
- refactor
- docs
- test
- chore
- perf
- security

Commit rules:
- one logical change per commit where practical
- include rationale in commit body for architecture-sensitive changes

## 6. Pull Request Process
Required PR sections:
- objective
- scope
- related docs and ADR references
- test evidence
- risk and rollback notes
- compatibility impact

PR size guidance:
- avoid large mixed-purpose PRs
- split by module or coherent capability

## 7. Review Process
Review gates:
- module owner review
- architecture boundary review for cross-service changes
- security review for auth, policy, secret, plugin, and connector changes
- DX review for SDK and CLI surface changes

Review checklist:
- boundary compliance
- interface stability
- error handling completeness
- telemetry coverage
- test coverage and quality
- documentation updates

## 8. Architecture Rules
- no domain-to-infrastructure leakage
- no hidden cross-service coupling
- no direct bypass of policy and auth checks
- no unapproved new extension points
- no circular dependencies

Any required architecture change must:
1. update architecture docs
2. add or update ADR
3. receive architecture review approval

## 9. Coding and Design Standards
- follow SOLID and clean architecture constraints
- use constructor-based dependency injection patterns
- maintain immutable boundary DTO patterns
- use consistent logging and error code taxonomy
- maintain tenant-aware behavior by default

## 10. Documentation Requirements
Every merged change must update relevant docs when applicable:
- interface changes update SDK and API docs
- behavior changes update guides and runbooks
- compatibility changes update migration and version notes
- new extension points update developer workflows and examples

## 11. Testing Requirements
Mandatory test categories by change type:
- unit tests for domain and utility logic
- integration tests for adapters and service interactions
- contract tests for API and event schemas
- security tests for auth, policy, tenant isolation changes
- performance tests for execution-path hot spots

Release-blocking checks:
- contract compatibility failures
- tenant isolation regressions
- policy bypass regressions
- critical security findings

## 12. Release Process
Release stages:
1. changes merged behind compatibility-safe contracts
2. candidate build with changelog and migration notes
3. automated validation and smoke tests
4. staged rollout
5. post-release verification

Rollback expectations:
- rollback strategy documented for each operationally significant change
- rollback tested in staging for risky releases

## 13. Versioning Policy
- semantic versioning for SDKs, CLI, and plugin contracts
- major for breaking changes
- minor for additive changes
- patch for fixes

Deprecation process:
- announce in release notes
- provide migration path
- enforce deprecation window before removal

## 14. Contribution Types and Special Rules
### 14.1 New Agent or Tool Plugin
- must use official SDK contracts
- must include manifest and compatibility metadata
- must pass security and policy validation

### 14.2 New Workflow Node or Trigger Type
- must update workflow schema and validation docs
- must include simulation and execution semantics tests
- requires architecture owner review

### 14.3 New Provider Type (Auth, Memory, Storage, Policy)
- requires threat model update
- requires tenancy and policy compliance validation
- requires operational monitoring integration

## 15. Documentation-First Rule
If behavior changes documented architecture or developer contracts:
- update docs first in same change set
- do not merge code-only behavior changes that invalidate docs

## 16. Contributor Onboarding Path
Day 1:
- read product, architecture, implementation playbook, and DX docs
- run local bootstrap and diagnostics
- complete first guided extension task

Week 1:
- complete one scoped contribution with tests and docs
- participate in one review cycle

## 17. Community and Internal Support
- dedicated discussion channels for SDK and plugin authors
- issue templates for bug, feature, and compatibility reports
- office-hour model for architecture and DX guidance

## 18. Quality Bar Summary
A contribution is complete only when:
- architecture rules are respected
- tests are comprehensive and passing
- observability and error handling are included
- security and policy controls are intact
- documentation is current
- reviewers can understand and support the change lifecycle
