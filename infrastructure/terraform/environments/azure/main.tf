provider "azurerm" {
  features {}
}

module "networking" {
  source = "../../modules/networking"
  name = "orchestrator-azure-vnet"
  cidr_block = "10.30.0.0/16"
}

module "kubernetes" {
  source = "../../modules/kubernetes"
  cluster_name = "orchestrator-aks"
  node_count = 3
}

module "database" {
  source = "../../modules/database"
  engine = "postgres"
  instance_class = "GP_Standard_D4s_v3"
  storage_gb = 100
}

module "monitoring" {
  source = "../../modules/monitoring"
  workspace_name = "orchestrator-law"
}

module "secrets" {
  source = "../../modules/secrets"
  secret_store_name = "orchestrator-keyvault"
}

module "identity" {
  source = "../../modules/identity"
  identity_provider = "entra-id"
}