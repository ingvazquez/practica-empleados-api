package com.practica.examen.domain.dto.request;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SaveEmployeesRequest {
	@NotEmpty(message = "Debe proporcionar al menos un empleado")
	@Size(max = 50, message = "No se pueden registrar más de 50 empleados por solicitud")
	private List<@Valid EmployeesRequest> empleados;
}
