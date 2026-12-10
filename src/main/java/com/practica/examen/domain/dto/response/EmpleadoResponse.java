package com.practica.examen.domain.dto.response;

import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.practica.examen.web.enums.EnumSexo;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmpleadoResponse {
	
	private Integer idEmpleado;

	private String primerNombre;

	private String segundoNombre;

	private String apellidoPaterno;

	private String apellidoMaterno;

	private Integer edad;

	private EnumSexo sexo;

	private Date fechaNacimiento;

	private String puesto;

	private LocalDateTime fechaAlta;

	private Boolean estado;
}
