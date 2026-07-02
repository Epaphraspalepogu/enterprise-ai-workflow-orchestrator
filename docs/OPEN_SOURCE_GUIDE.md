# Open Source Guide

## 1. Purpose
Define standards, governance, and community operations for releasing and maintaining the platform as a mature open-source project.

## 2. Open Source Goals
- transparent development and roadmap
- enterprise-grade quality with community participation
- secure and predictable release process
- extensible ecosystem for plugins and integrations

## 3. Repository Standards
Required repository files:
- README
- CONTRIBUTING
- CODE_OF_CONDUCT
- SECURITY
- LICENSE
- GOVERNANCE
- ROADMAP
- RELEASE_NOTES policy

Repository organization expectations:
- clear module boundaries
- explicit ownership metadata
- documented architecture and DX entry points

## 4. README Expectations
README must include:
- project mission and value proposition
- architecture overview diagram
- quickstart and local setup
- links to docs and examples
- support and community channels
- compatibility and release support statement

## 5. Contribution Guidelines
- issue-first or proposal-first for non-trivial changes
- architecture-sensitive changes require design notes
- test and documentation updates are mandatory
- compatibility impact must be declared in PR

## 6. Issue and PR Templates
Issue templates:
- bug report
- feature request
- security concern
- docs improvement
- plugin or integration request

PR template sections:
- summary
- motivation
- test evidence
- compatibility impact
- docs updated
- risk and rollback notes

## 7. Label Taxonomy
Recommended labels:
- kind bug
- kind feature
- kind docs
- kind security
- priority P0 to P3
- status needs triage
- status ready for review
- area sdk
- area runtime
- area ui
- area ops
- good first issue
- help wanted

## 8. Versioning and Release Policy
- semantic versioning for all public surfaces
- regular release cadence with patch windows
- documented deprecation and migration policy
- LTS policy for enterprise adopters

## 9. Governance Model
Recommended model:
- maintainers council for strategic direction
- area maintainers by subsystem
- RFC process for substantial changes
- transparent decision records

## 10. Maintainer Responsibilities
- triage issues and PRs
- enforce quality and security standards
- manage release quality gates
- mentor contributors and document decisions
- maintain roadmap and community communication

## 11. Community Guidelines
- inclusive and respectful communication norms
- contributor-first onboarding pathways
- clear escalation path for behavior violations

## 12. Code of Conduct
Adopt and enforce a clear code of conduct with:
- reporting path
- enforcement process
- confidentiality and anti-retaliation commitments

## 13. Security Policy
Security policy should include:
- private vulnerability disclosure process
- expected response timelines
- coordinated disclosure policy
- patch and advisory publication workflow

## 14. License Recommendation
Recommended license:
- Apache License 2.0

Rationale:
- enterprise-friendly
- explicit patent grant
- broad ecosystem compatibility

## 15. Release Notes Standard
Each release note includes:
- highlights
- fixes
- breaking changes
- migration guidance
- security updates
- known issues

## 16. Documentation Standards
Documentation categories:
- getting started
- architecture
- SDK and plugin references
- operations and runbooks
- troubleshooting and FAQ
- migration guides

Standards:
- docs updated in same PR when behavior changes
- examples and cookbook entries for major new features

## 17. Example Projects and Starter Templates
Provide and maintain:
- sample workflow project
- sample agent plugin
- sample tool connector
- sample self-hosted deployment profile

## 18. Plugin Marketplace Vision
Open-source ecosystem direction:
- curated plugin catalog with certification metadata
- quality and security scoring
- compatibility and dependency insights

## 19. Building an Active Community
Key programs:
- monthly release update and roadmap briefing
- maintainer office hours
- newcomer onboarding guides and first issue tracks
- community extension showcases

## 20. Open Source Readiness Checklist
- legal review complete
- security policy and disclosure channel active
- governance and maintainer roles defined
- contributor documentation complete
- release and support policy published
