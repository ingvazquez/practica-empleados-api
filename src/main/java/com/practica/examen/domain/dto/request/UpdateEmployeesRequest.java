package com.practica.examen.domain.dto.request;

import java.util.Date;

import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

import com.practica.examen.web.enums.EnumSexo;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateEmployeesRequest {
	@Size(max = 100)
	private String primerNombre;

	@Size(max = 100)
	private String segundoNombre;

	@Size(max = 100)
	private String apellidoPaterno;

	@Size(max = 100)
	private String apellidoMaterno;

	@Min(18)
	private Integer edad;

	private EnumSexo sexo;

	private Date fechaNacimiento;

	@Size(max = 100)
	private String puesto;

	private Boolean estado;
}
