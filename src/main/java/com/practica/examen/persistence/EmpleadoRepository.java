package com.practica.examen.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.practica.examen.domain.dto.response.EmpleadoResponse;
import com.practica.examen.domain.repository.EmployeeRepository;
import com.practica.examen.persistence.crud.EmpleadoCrudRepository;
import com.practica.examen.persistence.entity.Empleado;
import com.practica.examen.persistence.mapper.EmployeeMapper;

@Repository
public class EmpleadoRepository implements EmployeeRepository {

	@Autowired
	EmpleadoCrudRepository empleadoCrudRepository;

	@Autowired
	EmployeeMapper employeeMapper;

	@Override
	public List<EmpleadoResponse> allEmployees() {
		List<Empleado> empleados = (List<Empleado>) empleadoCrudRepository.findAll();
		return employeeMapper.entitysToDomains(empleados);
	}

	@Override
	public Optional<EmpleadoResponse> getEmployee(Integer idEmpleado) {
		return empleadoCrudRepository.findById(idEmpleado).map(empleado -> employeeMapper.entityToDomain(empleado));
	}

	@Override
	public List<EmpleadoResponse> saveEmployees(List<Empleado> empleados) {
		List<Empleado> empleadosGuardados = (List<Empleado>) empleadoCrudRepository.saveAll(empleados);
		return employeeMapper.entitysToDomains(empleadosGuardados);
	}

	@Override
	public EmpleadoResponse updateEmployees(Empleado empleado) {
		return employeeMapper.entityToDomain(empleadoCrudRepository.save(empleado));
	}

	@Override
	public void delete(Integer idEmpleado) {
		empleadoCrudRepository.deleteById(idEmpleado);
	}

	@Override
	public List<EmpleadoResponse> searchEmployees(String nombre) {
		List<Empleado> empleados = empleadoCrudRepository.findByPrimerNombreContainingIgnoreCase(nombre);
		return employeeMapper.entitysToDomains(empleados);
	}

}
