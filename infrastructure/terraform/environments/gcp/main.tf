provider "google" {
  project = var.project_id
  region = var.region
}

module "networking" {
  source = "../../modules/networking"
  name = "orchestrator-gcp-vpc"
  cidr_block = "10.40.0.0/16"
}

module "kubernetes" {
  source = "../../modules/kubernetes"
  cluster_name = "orchestrator-gke"
  node_count = 3
}

module "database" {
  source = "../../modules/database"
  engine = "postgres"
  instance_class = "db-custom-4-16384"
  storage_gb = 100
}

module "monitoring" {
  source = "../../modules/monitoring"
  workspace_name = "orchestrator-cloud-monitoring"
}

module "secrets" {
  source = "../../modules/secrets"
  secret_store_name = "orchestrator-secret-manager"
}

module "identity" {
  source = "../../modules/identity"
  identity_provider = "iam"
}

variable "project_id" {
  type = string
  default = "orchestrator-project"
}

variable "region" {
  type = string
  default = "us-central1"
}