package com.practica.examen.domain.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {
	private boolean success;
	private T data;
	private ApiError error;
	private String message;
	private LocalDateTime timestamp = LocalDateTime.now();

	// Constructor para éxito
	public ApiResponse(T data, String message) {
		this.success = true;
		this.data = data;
		this.message = message;
	}

	// Constructor para error
	public ApiResponse(ApiError error) {
		this.success = false;
		this.error = error;
	}
}
