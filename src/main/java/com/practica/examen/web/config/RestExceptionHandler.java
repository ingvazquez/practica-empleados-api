package com.practica.examen.web.config;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.practica.examen.domain.dto.ApiError;
import com.practica.examen.domain.dto.ApiResponse;

@ControllerAdvice
public class RestExceptionHandler {

	@Autowired
	private ObjectMapper objectMapper;
	
	private static final Logger log = Logger.getLogger(RestExceptionHandler.class);
	
	// Manejo de NoSuchElementException
	@ExceptionHandler(NoSuchElementException.class)
	protected ResponseEntity<ApiResponse<Object>> handleNoSuchElement(NoSuchElementException exc) {
		return buildResponseEntity(HttpStatus.BAD_REQUEST, exc, "Revisar información");
	}

	// Manejo de DuplicateKeyException
	@ExceptionHandler(DuplicateKeyException.class)
	protected ResponseEntity<ApiResponse<Object>> handleDuplicateKey(DuplicateKeyException exc) {
		return buildResponseEntity(HttpStatus.BAD_REQUEST, exc, "Ups");
	}

	// Manejo de IllegalArgumentException
	@ExceptionHandler(IllegalArgumentException.class)
	protected ResponseEntity<ApiResponse<Object>> handleIllegalArgument(IllegalArgumentException exc) {
		return buildResponseEntity(HttpStatus.BAD_REQUEST, exc, "Ups");
	}

	// Manejo de MethodArgumentTypeMismatchException
	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	protected ResponseEntity<ApiResponse<Object>> handleMethodArgumentTypeMismatch(
			MethodArgumentTypeMismatchException exc) {
		return buildResponseEntity(HttpStatus.BAD_REQUEST,
				new RuntimeException("Tipo de argumento inválido para el parámetro: " + exc.getName()), "Ups");
	}

	// Manejo de DataIntegrityViolationException (JPA/Spring Data)
	@ExceptionHandler(DataIntegrityViolationException.class)
	protected ResponseEntity<ApiResponse<Object>> handleDataIntegrity(DataIntegrityViolationException exc) {
		return buildResponseEntity(HttpStatus.CONFLICT,
				new RuntimeException("Violación de integridad de datos: " + exc.getRootCause().getMessage()), "Ups");
	}

	// Manejo de validaciones @Valid en DTOs
	@ExceptionHandler
	protected ResponseEntity<ApiResponse<Object>> handleException(InvalidDataException exc) {
		String error;
		if (exc.getMessage() == null) {
			error = exc.getResult().getFieldErrors().stream().map(FieldError::getDefaultMessage).findFirst()
					.orElse("Error de validación");
		} else {
			error = exc.getMessage();
		}
		return buildResponseEntity(HttpStatus.BAD_REQUEST, new RuntimeException(error), "Data enviada es invalida");
	}

	// Manejo genérico de cualquier otra excepción error de server
	@ExceptionHandler(Exception.class)
	protected ResponseEntity<ApiResponse<Object>> handleAllExceptions(Exception exc) {
		exc.printStackTrace(); // Log completo
		return buildResponseEntity(HttpStatus.INTERNAL_SERVER_ERROR,
				new RuntimeException("Se presento un problema, reporte e intente luego."), exc.getMessage());
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	protected ResponseEntity<ApiResponse<Object>> handleHttpMessageNotReadable(HttpMessageNotReadableException exc) {
		String message = "JSON inválido";
		Throwable cause = exc.getCause();
		if (cause instanceof InvalidFormatException) {
			InvalidFormatException ife = (InvalidFormatException) cause;
			Class<?> targetType = ife.getTargetType();
			if (targetType.isEnum()) {
				String valoresPermitidos = Arrays.stream(targetType.getEnumConstants()).map(Object::toString)
						.collect(Collectors.joining(", "));
				message = "Valor inválido. Valores permitidos: " + valoresPermitidos;
			}
		}
		return buildResponseEntity(HttpStatus.BAD_REQUEST, new RuntimeException(message), "Error de validación");
	}

	private ResponseEntity<ApiResponse<Object>> buildResponseEntity(HttpStatus status, Exception exc, String errors) {

		ApiError error = new ApiError(status.value(), errors, exc.getMessage());
		ApiResponse<Object> response = new ApiResponse<>(error);
		
		try {
			log.error("Error controlado en el microservicio: " + objectMapper.writeValueAsString(response));
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		
		return new ResponseEntity<>(response, status);
	}
}