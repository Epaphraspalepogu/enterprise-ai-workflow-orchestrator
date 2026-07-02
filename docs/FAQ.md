# FAQ

## Is the platform production ready?
Yes, v1.0 includes deployment, observability, security, and operations guidance with validation artifacts.

## Does it support multi-cloud?
Yes, infrastructure contracts are provider-independent with environment compositions for AWS, Azure, and GCP.

## Are SDKs included?
Contract-level SDK usage examples are included under sdk/ for Java, Python, TypeScript, Go, and .NET.

## Can I extend with custom tools and agents?
Yes, via runtime and registry contracts documented in docs and examples.

## How are secrets handled?
Secrets are referenced externally and injected via deployment/runtime mechanisms; avoid plaintext in configs.

## Where do I start debugging failures?
Use docs/TROUBLESHOOTING.md and docs/OPERATIONS_RUNBOOK.md.
