variable "name" { type = string }
variable "cidr_block" { type = string }

output "network_name" { value = var.name }
output "network_cidr" { value = var.cidr_block }