variable "engine" { type = string }
variable "instance_class" { type = string }
variable "storage_gb" { type = number }

output "database_engine" { value = var.engine }
output "database_instance_class" { value = var.instance_class }