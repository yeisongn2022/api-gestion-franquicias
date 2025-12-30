# 1. Definición de proveedores
terraform {
  required_providers {
    mongodbatlas = {
      source  = "mongodb/mongodbatlas"
      version = "~> 1.0"
    }
  }
}

# 2. Configuración del proveedor (se pasan por variables de entorno por seguridad)
provider "mongodbatlas" {}

# 3. Recurso de Cluster MongoDB Atlas
resource "mongodbatlas_cluster" "cluster_franquicias" {
  project_id   = var.atlas_project_id
  name         = "cluster-franquicias-prueba"
  cluster_type = "REPLICASET"

  # Configuración del proveedor de nube
  provider_name               = "AWS"
  provider_instance_size_name = "M0_FREE" # Nivel gratuito (Sandbox)

  replication_specs {
    regions_config {
      region_name     = "US_EAST_1"
      electable_nodes = 3
      priority        = 7
      read_only_nodes = 0
    }
  }
}

# 4. Variable para no dejar el ID en texto plano (Buenas prácticas)
variable "atlas_project_id" {
  description = "ID del proyecto en MongoDB Atlas"
  type        = string
  default     = "id_del_proyecto_aca"
}