variable "cluster_name" { type = string }
variable "node_count" { type = number }

output "cluster_name" { value = var.cluster_name }
output "node_count" { value = var.node_count }