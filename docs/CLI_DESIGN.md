# CLI Design

## 1. Purpose
Define the official command-line interface for developer onboarding, workflow authoring, validation, execution, publishing, diagnostics, and plugin operations.

## 2. CLI Design Goals
- predictable command hierarchy
- low-friction local development
- script-friendly output and exit codes
- strong alignment with platform contracts and policies
- discoverable help and examples

## 3. CLI Principles
- command nouns match platform concepts
- defaults are safe and policy-aware
- dry-run modes for high-impact operations
- machine-readable output modes for CI pipelines
- clear, actionable error messages

## 4. Command Hierarchy
Root command: platform

Core command groups:
- platform init
- platform login
- platform whoami
- platform context
- platform new
- platform validate
- platform run
- platform publish
- platform deploy
- platform logs
- platform replay
- platform plugins
- platform doctor
- platform version
- platform help

Extended command groups:
- platform workflow
- platform execution
- platform agent
- platform tool
- platform prompt
- platform knowledge
- platform approval
- platform analytics
- platform admin

## 5. Core Commands
### 5.1 Initialization and Auth
- platform init
  - initialize project scaffold and local config
- platform login
  - authenticate user or service identity
- platform whoami
  - show current identity and scopes
- platform context
  - view and switch workspace, project, environment

### 5.2 Authoring and Validation
- platform new workflow
  - create workflow from template or blank
- platform validate
  - validate workflow, plugin, or package contracts

### 5.3 Execution and Runtime Operations
- platform run
  - run workflow locally or against remote environment
- platform logs
  - stream or fetch logs for executions and services
- platform replay
  - request execution replay artifact generation

### 5.4 Publishing and Deployment
- platform publish
  - publish workflow version or extension package
- platform deploy
  - promote approved versions to target environment

### 5.5 Plugin Operations
- platform plugins list
- platform plugins install
- platform plugins uninstall
- platform plugins validate
- platform plugins publish
- platform plugins doctor

### 5.6 Diagnostics
- platform doctor
  - environment and dependency diagnostics
- platform version
  - CLI and compatibility details

## 6. Command Behavior Standards
- all mutating commands support confirmation or force flags
- destructive operations require explicit intent
- long-running commands return operation id and status polling guidance
- deterministic exit codes for automation

## 7. Output Modes
Supported output modes:
- human-readable table and summary
- structured json for automation
- concise mode for scripts

Output requirements:
- include correlation id when available
- include remediation hints on failures

## 8. Developer Workflows with CLI

### 8.1 First-Day Workflow
1. platform login
2. platform init
3. platform context set workspace, project, environment
4. platform new workflow
5. platform validate
6. platform run local simulation
7. platform publish draft

### 8.2 Agent Extension Workflow
1. platform new agent
2. platform validate agent
3. platform run agent-test-suite
4. platform plugins publish agent-package

### 8.3 Tool Extension Workflow
1. platform new tool
2. platform validate tool
3. platform run tool-test-suite
4. platform plugins publish tool-package

### 8.4 Runtime Investigation Workflow
1. platform execution list
2. platform logs execution id
3. platform replay execution id
4. platform analytics execution-summary

## 9. Local Development Integration
CLI should provide:
- local stack start and stop aliases
- seed data loader
- sample workflow installer
- profile-based run modes

## 10. Security and Governance in CLI
- commands enforce scoped access tokens
- publish and deploy commands run policy pre-checks
- CLI never prints secret values
- audit-relevant operations include traceable metadata

## 11. UX and Help Design
- every command includes examples
- command help explains concept before options
- suggestion engine proposes nearest valid command on typos
- warnings are structured as actionable next steps

## 12. Backward Compatibility Policy for CLI
- command and option stability guaranteed within major version
- deprecated commands emit warning with migration command
- removal occurs only after published deprecation window

## 13. Future Enhancements
- interactive mode for guided setup and publishing
- shell completion for major shells
- extension marketplace browsing from CLI
- policy simulation assistant for deployment workflows
