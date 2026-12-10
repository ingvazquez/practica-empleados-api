package com.practica.examen.domain.repository;

import java.util.List;
import java.util.Optional;

import com.practica.examen.domain.dto.response.EmpleadoResponse;
import com.practica.examen.persistence.entity.Empleado;

public interface EmployeeRepository {

	// ===================================================
	// * -------------LISTA DE EMPLEADOS-----------------
	// ===================================================
	List<EmpleadoResponse> allEmployees();

	// ===================================================
	// * ---------DETALLE DE UN EMPLEADO POR ID-----------
	// ===================================================
	Optional<EmpleadoResponse> getEmployee(Integer idEmpleado);

	// ===================================================
	// * ---------INSERTA UNO O VARIOS EMPLEADOS----------
	// ===================================================
	List<EmpleadoResponse> saveEmployees(List<Empleado> empleados);

	// ===================================================
	// * ACTUALIZA TODOS O ALGUNOS CAMPOS DE UN EMPLEADOS-
	// ===================================================
	EmpleadoResponse updateEmployees(Empleado empleado);

	// ===================================================
	// * ------------ELIMINA EMPLEADO POR ID--------------
	// ===================================================
	void delete(Integer idEmpleado);
	
	// ===================================================
	// * ---------BUSCAR EMPLEADOS POR NOMBRE-------------
	// ===================================================
	List<EmpleadoResponse> searchEmployees(String nombre);
}
