package com.practica.examen.web.controller;

import java.util.List;

import javax.validation.Valid;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.practica.examen.domain.dto.ApiResponse;
import com.practica.examen.domain.dto.request.SaveEmployeesRequest;
import com.practica.examen.domain.dto.request.UpdateEmployeesRequest;
import com.practica.examen.domain.dto.response.EmpleadoResponse;
import com.practica.examen.domain.service.EmployeeService;
import com.practica.examen.web.config.InvalidDataException;
import com.practica.examen.web.enums.Enumemployee;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

	@Autowired
	EmployeeService employeeService;

	private static Logger log = Logger.getLogger(EmployeeController.class);

	/**
	 * DEVUELVE EL LISTADO DE TODOS LOS EMPLEADOS REGISTRADOS
	 * 
	 * @return
	 */
	@GetMapping
	public ResponseEntity<ApiResponse<List<EmpleadoResponse>>> findAllEmployees() {
		return ResponseEntity.ok(new ApiResponse<>(employeeService.getEmployeeAll(),
				Enumemployee.MENSAJE_EXITOSO_EMPLEADOS_OBTENIDOS.getDescription()));
	}

	/**
	 * RECUPERA EL DETALLE DE UN EMPLEADO POR SU ID
	 * 
	 * @param id
	 * @return
	 */
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<EmpleadoResponse>> getEmployeeForId(@PathVariable Integer id) {
		return ResponseEntity.ok(new ApiResponse<>(employeeService.getEmployee(id),
				Enumemployee.MENSAJE_EXITOSO_EMPLEADO_OBTENIDO.getDescription()));
	}

	/**
	 * PERMITE INSERTAR UNO O VARIOS EMPLEADOS EN UNA MISMA PETICIÓN
	 * 
	 * @param request
	 * @param result
	 * @return
	 */
	@PostMapping
	public ResponseEntity<ApiResponse<List<EmpleadoResponse>>> saveEmployees(
			@Valid @RequestBody SaveEmployeesRequest request, BindingResult result) {

		if (result.hasErrors()) {
			log.info(Enumemployee.MENSAJE_ERROR_ENTRADA_AL_GUARDAR_EMPLEADO.getDescription());
			throw new InvalidDataException(result);
		}

		ApiResponse<List<EmpleadoResponse>> response = new ApiResponse<>(employeeService.saveEmployees(request),
				Enumemployee.MENSAJE_EXITOSO_EMPLEADO_REGISTRADOS.getDescription());
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	/**
	 * ACTUALIZA TODOS O ALGUNOS DE LOS CAMPOS DE UN EMPLEADO
	 * 
	 * @param id
	 * @param request
	 * @param result
	 * @return
	 */
	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<EmpleadoResponse>> updateeEmployee(@PathVariable Integer id,
			@Valid @RequestBody UpdateEmployeesRequest request, BindingResult result) {

		if (result.hasErrors()) {
			log.info(Enumemployee.MENSAJE_ERROR_ENTRADA_AL_MODIFICAR_EMPLEADO.getDescription());
			throw new InvalidDataException(result);
		}
		ApiResponse<EmpleadoResponse> response = new ApiResponse<>(employeeService.updateEmployee(id, request),
				Enumemployee.MENSAJE_EXITOSO_EMPLEADO_MODIFICADO.getDescription());
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}

	/**
	 * ELIMINA UN EMPLEADO POR SU ID
	 * 
	 * @param id
	 * @return
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteEmployee(@PathVariable Integer id) {
		employeeService.deleteEmployee(id);

		ApiResponse<Void> response = new ApiResponse<>(null,
				Enumemployee.MENSAJE_EXITOSO_EMPLEADO_ELIMINADO.getDescription());

		return ResponseEntity.ok(response);
	}

	/**
	 * BUSCAR EMPLEADOS POR NOMBRE (BUSQUEDA PARCIAL)
	 * 
	 * @param name
	 * @return
	 */
	@GetMapping("/search")
	public ResponseEntity<ApiResponse<List<EmpleadoResponse>>> searchEmployees(@RequestParam String name) {

		return ResponseEntity.ok(new ApiResponse<>(employeeService.searchEmployees(name),
				Enumemployee.MENSAJE_EXITOSO_EMPLEADOS_OBTENIDOS.getDescription()));
	}
}
