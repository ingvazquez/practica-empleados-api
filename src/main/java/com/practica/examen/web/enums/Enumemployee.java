package com.practica.examen.web.enums;

public enum Enumemployee {
	MENSAJE_EXITOSO_EMPLEADOS_OBTENIDOS {
		public String getDescription() {
			return "Empleados obtenidos correctamente";
		}
	},
	SIN_EMPLEADOS {
		public String getDescription() {
			return "No hay empleados que mostrar";
		}
	},
	EMPLEADO_NO_EXISTE {
		public String getDescription() {
			return "No se encontro el empleado con el id:";
		}
	},
	MENSAJE_EXITOSO_EMPLEADO_OBTENIDO {
		public String getDescription() {
			return "Empleado obtenido correctamente";
		}
	},
	ID_EMPLEADO_NULL {
		public String getDescription() {
			return "El ID del empleado no puede ser null";
		}
	},
	MENSAJE_EXITOSO_EMPLEADO_REGISTRADOS {
		public String getDescription() {
			return "Empleados registrados correctamente";
		}
	},
	MENSAJE_EXITOSO_EMPLEADO_MODIFICADO {
		public String getDescription() {
			return "Empleado modificado correctamente";
		}
	},
	MENSAJE_EXITOSO_EMPLEADO_ELIMINADO {
		public String getDescription() {
			return "Empleados eliminado correctamente";
		}
	},
	SIN_COINCIDENCIAS_EMPLEADOS {
		public String getDescription() {
			return "No hay coincidencias que mostrar con el nombre:";
		}
	},
	MENSAJE_ERROR_ENTRADA_AL_GUARDAR_EMPLEADO {
		public String getDescription() {
			return "Error controlado en el controller : Al querer guardar el empleado";
		}
	},
	MENSAJE_ERROR_ENTRADA_AL_MODIFICAR_EMPLEADO {
		public String getDescription() {
			return "Error controlado en el controller : Al querer modificar el empleado";
		}
	};

	public abstract String getDescription();
}
