# Developer Guide

## 1. Purpose
This guide defines how developers build, extend, and operate capabilities on the Enterprise AI Workflow Control Plane without reading internal implementation details.

It is aligned with approved product, architecture, UX, and implementation documents.

## 2. Audience
- Backend engineers building workflows and integrations
- AI engineers building agents and prompt assets
- Platform engineers extending runtime capabilities
- Enterprise teams building internal plugins and connectors

## 3. Developer Experience Principles
| Principle | Why It Matters |
|---|---|
| Convention over configuration | Reduces setup time and prevents inconsistent project structures |
| Developer-first APIs | Keeps workflows and extensions intuitive under complexity |
| Extensibility by contract | Enables safe platform evolution without forking core code |
| Strong typing and schema validation | Prevents runtime failures and improves confidence |
| Discoverability | Lets engineers find capabilities quickly via CLI, docs, and registries |
| Minimal boilerplate | Improves productivity and lowers maintenance burden |
| Backward compatibility | Protects enterprise integrations over long upgrade cycles |
| Semantic versioning | Makes change impact explicit and manageable |
| Stable interfaces | Enables parallel team development with fewer regressions |
| Consistent extension points | Reduces learning curve for all plugin types |
| Security and policy by default | Prevents unsafe shortcuts in enterprise environments |
| Observable-by-default components | Simplifies debugging and operational handoff |

## 4. Core Developer Concepts
- Workspace: organizational boundary and policy scope
- Project: domain or product boundary for workflows and assets
- Environment: lifecycle boundary for dev, staging, and production
- Workflow: versioned execution graph
- Execution: runtime instance of a workflow version
- Agent: AI behavior unit with governed contracts
- Tool: callable integration capability
- Plugin: packaged extension implementing approved contracts
- Registry: catalog for discovery and lifecycle controls

## 5. What Developers Can Extend
- Agent types and packaged agent plugins
- Tool connectors for enterprise systems
- Workflow node types
- Trigger providers
- Authentication providers
- Notification channels
- Memory providers
- Storage providers
- Evaluation providers
- Policy providers

## 6. Extension Lifecycle (Universal)
1. Initialize extension project from official template.
2. Implement required interfaces and metadata contract.
3. Validate contract compatibility locally.
4. Run quality suite: unit, contract, integration, security checks.
5. Package and sign artifact.
6. Publish to internal registry as draft.
7. Submit for review and approval.
8. Promote to target environments.
9. Monitor usage, errors, and deprecation signals.

## 7. Local Development Experience
### 7.1 One-Day Productivity Goal
A new engineer should be able to:
- bootstrap environment
- run platform locally
- create sample workflow
- run validation and simulation
- build and test one extension
within one day.

### 7.2 Local Workflow
1. Initialize local workspace from starter template.
2. Start local dependency stack using containerized profile.
3. Seed sample data and sample workflows.
4. Run service profile needed for current task.
5. Develop extension using SDK and local mocks.
6. Validate contracts and run tests.
7. Run workflow simulation and inspect logs/traces.
8. Publish extension to local registry for end-to-end verification.

### 7.3 Local Tooling Expectations
- profile-driven service startup modes
- local mock services for external dependencies
- deterministic sample datasets
- hot reload for extension packages where safe
- integrated diagnostics command for environment checks

### 7.4 Foundation Layer Baseline
The repository now includes a shared Foundation Layer under `platform/`.

Developer expectations:
- build against shared contracts instead of cross-module concrete classes
- extend API behavior through `platform/api-foundation` response and exception patterns
- use `platform/testing-kit` for deterministic unit and integration test setup
- keep workflow, agent, tool, and business logic out of foundation modules

## 8. Documentation Strategy for Developers
Documentation layers:
- Quickstart: first-run setup and first extension
- Tutorials: guided outcomes by persona
- How-to Guides: goal-oriented practical tasks
- API and SDK Reference: exhaustive interface docs
- Cookbooks: common enterprise patterns
- Troubleshooting: known issues and remediation
- Migration Guides: version-to-version changes
- FAQ: frequent setup, policy, and compatibility questions

Documentation rules:
- every public interface has reference docs
- every extension point has at least one workflow example
- every breaking change ships with migration guidance

Current implementation reference:
- `docs/FOUNDATION_LAYER.md`

## 9. Sample Extension Workflows (No Code)
### 9.1 Create New Agent
1. Start from Agent extension template.
2. Define metadata including risk and policy labels.
3. Define input and output contract references.
4. Bind prompt version and allowed tool set.
5. Run local simulation scenarios.
6. Package, sign, and publish as draft.
7. Complete review gates and promote.

### 9.2 Create New Tool
1. Start from Tool extension template.
2. Define capability manifest and auth requirements.
3. Define input and output contracts and retry safety class.
4. Validate against local test harness and policy checks.
5. Package and sign.
6. Register and approve in tool registry.
7. Configure scope and secret references per environment.

### 9.3 Create New Workflow Node
1. Define node type metadata and semantic behavior.
2. Extend node contract manifest and validation constraints.
3. Register node plugin in extension catalog.
4. Verify node appears in builder library.
5. Validate execution semantics with simulation and replay tests.

### 9.4 Create New Trigger
1. Define trigger schema and auth model.
2. Implement trigger provider contract.
3. Validate trigger delivery guarantees and idempotency behavior.
4. Register trigger plugin and enable by policy.

### 9.5 Add New Authentication Provider
1. Define provider metadata and claim mapping contract.
2. Configure trust and token verification settings.
3. Validate tenant mapping and role resolution.
4. Complete security review and release with staged rollout.

### 9.6 Add New Memory Provider
1. Define storage and retrieval capability contract.
2. Validate retention and policy compatibility.
3. Test latency and fallback behavior.
4. Register provider and map to approved environments.

### 9.7 Publish and Share Plugin Internally
1. Publish signed artifact to internal plugin registry.
2. Add documentation, compatibility matrix, and usage notes.
3. Request certification and approval.
4. Announce extension through platform release channel.
5. Track adoption and support lifecycle.

## 10. SDK Versioning and Compatibility
See SDK_DESIGN.md for authoritative versioning policy.

High-level guarantees:
- semantic versioning for all SDK and plugin interfaces
- additive change preference inside major versions
- published deprecation windows with migration guides
- compatibility matrix by platform version and extension version

## 11. Safety and Governance Expectations
- policy and security checks are mandatory for extension publication
- tenant and environment scope constraints cannot be bypassed
- secret material is referenced, never embedded
- observability hooks are required for all extension execution paths

## 12. Developer Experience Review
### Productivity Assessment
- One-day productivity is achievable with templates, local profiles, and contract-first docs.

### External Contributor Assessment
- Extension contracts and publishing workflow support external internal teams without core code changes.

### Enterprise Safety Assessment
- Signed artifacts, policy checks, and compatibility gates support safe plugin adoption.

### Upgrade Stability Assessment
- SemVer and compatibility matrices enable controlled upgrades.

### Remaining Friction
1. Policy and governance learning curve for new teams.
2. Multi-environment configuration complexity.
3. Debugging distributed extension behavior in large deployments.

### Recommended Improvements
1. Add interactive extension wizard in CLI.
2. Publish role-based onboarding tracks.
3. Add dependency and compatibility visualizer in registry UI.
4. Provide canned local profiles for common enterprise stacks.

## 13. Related Documents
- SDK_DESIGN.md
- PLUGIN_FRAMEWORK.md
- CLI_DESIGN.md
- CONTRIBUTING_GUIDE.md
- IMPLEMENTATION_PLAYBOOK.md
