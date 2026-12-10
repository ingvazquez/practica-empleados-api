package com.practica.examen.domain.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiError {
	private Integer code;
	private String message;
	private String details;

	// 🔹 Constructor vacío requerido por Jackson
	public ApiError() {
	}

	public ApiError(Integer code, String message, String details) {
		this.code = code;
		this.message = message;
		this.details = details;
	}
}
