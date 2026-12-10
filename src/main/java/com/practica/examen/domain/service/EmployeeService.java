package com.practica.examen.domain.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import javax.transaction.Transactional;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practica.examen.domain.dto.request.SaveEmployeesRequest;
import com.practica.examen.domain.dto.request.UpdateEmployeesRequest;
import com.practica.examen.domain.dto.response.EmpleadoResponse;
import com.practica.examen.domain.repository.EmployeeRepository;
import com.practica.examen.persistence.entity.Empleado;
import com.practica.examen.persistence.mapper.EmployeeMapper;
import com.practica.examen.web.enums.Enumemployee;

@Service
public class EmployeeService {

	@Autowired
	EmployeeRepository employeeRepository;

	@Autowired
	EmployeeMapper employeeMapper;

	private static Logger log = Logger.getLogger(EmployeeService.class);

	public List<EmpleadoResponse> getEmployeeAll() {
		List<EmpleadoResponse> employees = employeeRepository.allEmployees();

		// VALIDA SI EXISTEN EMPLEADOS
		if (employees.isEmpty()) {
			log.info(Enumemployee.SIN_EMPLEADOS.getDescription());
			throw new NoSuchElementException(Enumemployee.SIN_EMPLEADOS.getDescription());
		}
		return employees;
	}

	public EmpleadoResponse getEmployee(Integer idEmpleado) {

		// *VALIDA SI idEmpleado ES NULL
		if (idEmpleado == null) {
			log.info(Enumemployee.ID_EMPLEADO_NULL.getDescription());
			throw new NoSuchElementException(Enumemployee.ID_EMPLEADO_NULL.getDescription());
		}
		Optional<EmpleadoResponse> empleado = employeeRepository.getEmployee(idEmpleado);

		// VALIDA SI EXISTE EL EMPLEADO
		if (empleado.isEmpty()) {
			log.info(Enumemployee.EMPLEADO_NO_EXISTE.getDescription());
			throw new NoSuchElementException(Enumemployee.EMPLEADO_NO_EXISTE.getDescription() + idEmpleado);
		}
		return empleado.get();
	}

	@Transactional
	public List<EmpleadoResponse> saveEmployees(SaveEmployeesRequest request) {
		// CONVIERTE LA LISTA DE LOS EMPLEADOS A ENTIDADES
		List<Empleado> empleados = employeeMapper.requestsToEntities(request.getEmpleados());

		// RECORRE LA LISTA PARA SETEAR LA FECHA ACTUAL Y EL ESTADO
		empleados.forEach(empleado -> {
			empleado.setFechaAlta(LocalDateTime.now());
			empleado.setEstado(empleado.getEstado() != null ? empleado.getEstado() : true);
		});

		return employeeRepository.saveEmployees(empleados);
	}

	@Transactional
	public EmpleadoResponse updateEmployee(Integer idEmpleado, UpdateEmployeesRequest request) {
		// *VALIDA SI EXISTE EL EMPLEADO
		EmpleadoResponse empleado = this.getEmployee(idEmpleado);
		Empleado empleadoEntity = employeeMapper.domainToEntity(empleado);

		// VALIDA LOS NULOS MEDIANTE MapStruct
		employeeMapper.updateEntity(request, empleadoEntity);

		return employeeRepository.updateEmployees(empleadoEntity);
	}

	@Transactional
	public void deleteEmployee(Integer idEmpleado) {
		// *VALIDA SI EXISTE EL EMPLEADO
		this.getEmployee(idEmpleado);

		employeeRepository.delete(idEmpleado);
	}

	public List<EmpleadoResponse> searchEmployees(String name) {
		List<EmpleadoResponse> empleados = employeeRepository.searchEmployees(name);
		// VALIDA SI ENCUENTRA COINCIDENCIAS DE EMPLEADOS
		if (empleados.isEmpty()) {
			log.info(Enumemployee.SIN_COINCIDENCIAS_EMPLEADOS.getDescription());
			throw new NoSuchElementException(Enumemployee.SIN_COINCIDENCIAS_EMPLEADOS.getDescription() + name);
		}

		return empleados;
	}
}
