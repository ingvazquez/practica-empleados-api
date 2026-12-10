package com.practica.examen.domain.dto.request;

import java.util.Date;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.practica.examen.web.enums.EnumSexo;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeesRequest {

	@NotBlank(message = "El primer nombre es obligatorio")
	@Size(max = 50, message = "El primer nombre no debe superar los 50 caracteres")
	private String primerNombre;

	@Size(max = 50, message = "El segundo nombre no debe superar los 50 caracteres")
	private String segundoNombre;

	@NotBlank(message = "El apellido paterno es obligatorio")
	@Size(max = 50, message = "El apellido paterno no debe superar los 50 caracteres")
	private String apellidoPaterno;

	@Size(max = 50, message = "El apellido materno no debe superar los 50 caracteres")
	private String apellidoMaterno;

	@NotNull(message = "La edad es obligatoria")
	@Min(value = 18, message = "La edad mínima permitida es de 18 años")
	@Max(value = 100, message = "La edad máxima permitida es de 100 años")
	private Integer edad;

	@NotNull(message = "El sexo es obligatorio")
	private EnumSexo sexo;

	@NotNull(message = "La fecha de nacimiento es obligatoria")
	@Past(message = "La fecha de nacimiento debe ser anterior a la fecha actual")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
	private Date fechaNacimiento;

	@NotBlank(message = "El puesto es obligatorio")
	@Size(max = 100, message = "El puesto no debe superar los 100 caracteres")
	private String puesto;

	private Boolean estado;
}
