provider "aws" {
  region = var.region
}

module "networking" {
  source = "../../modules/networking"
  name = "orchestrator-aws-vpc"
  cidr_block = "10.20.0.0/16"
}

module "kubernetes" {
  source = "../../modules/kubernetes"
  cluster_name = "orchestrator-eks"
  node_count = 3
}

module "database" {
  source = "../../modules/database"
  engine = "postgres"
  instance_class = "db.m6g.large"
  storage_gb = 100
}

module "monitoring" {
  source = "../../modules/monitoring"
  workspace_name = "orchestrator-amp"
}

module "secrets" {
  source = "../../modules/secrets"
  secret_store_name = "orchestrator-secretsmanager"
}

module "identity" {
  source = "../../modules/identity"
  identity_provider = "iam"
}

variable "region" {
  type = string
  default = "us-east-1"
}