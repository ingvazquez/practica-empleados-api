package com.practica.examen.domain.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse {
	private int status;

	private String message;

	private LocalDateTime timestamp;

	List<String> errors;

	ErrorResponse(String message) {
		this.message = message;
	}
}
