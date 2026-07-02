# Terraform Infrastructure

Provider-independent IaC modules for AWS, Azure, and GCP.

## Modules
- networking
- kubernetes
- database
- monitoring
- secrets
- identity

## Environments
- environments/aws
- environments/azure
- environments/gcp

## Validation
```bash
terraform -chdir=infrastructure/terraform/environments/aws init -backend=false
terraform -chdir=infrastructure/terraform/environments/aws validate
```
