package com.practica.examen.domain.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.practica.examen.domain.dto.request.EmployeesRequest;
import com.practica.examen.domain.dto.request.SaveEmployeesRequest;
import com.practica.examen.domain.dto.request.UpdateEmployeesRequest;
import com.practica.examen.domain.dto.response.EmpleadoResponse;
import com.practica.examen.domain.repository.EmployeeRepository;
import com.practica.examen.persistence.entity.Empleado;
import com.practica.examen.persistence.mapper.EmployeeMapper;
import com.practica.examen.web.enums.EnumSexo;
import com.practica.examen.web.enums.Enumemployee;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

	@Mock
	private EmployeeRepository employeeRepository;

	@Mock
	private EmployeeMapper employeeMapper;

	@InjectMocks
	private EmployeeService employeeService;

	private EmpleadoResponse empleadoResponse;
	private Empleado empleado;

	@BeforeEach
	void setUp() {
		empleadoResponse = new EmpleadoResponse();
		empleadoResponse.setIdEmpleado(1);
		empleadoResponse.setPrimerNombre("Concep");
		empleadoResponse.setApellidoPaterno("Vazquez");
		empleadoResponse.setEdad(30);
		empleadoResponse.setSexo(EnumSexo.MASCULINO);
		empleadoResponse.setFechaNacimiento(new Date());
		empleadoResponse.setPuesto("Desarrollador");
		empleadoResponse.setEstado(true);

		empleado = new Empleado();
		empleado.setIdEmpleado(1);
		empleado.setPrimerNombre("Antonio");
		empleado.setApellidoPaterno("Vazquez");
		empleado.setEdad(38);
		empleado.setSexo(EnumSexo.MASCULINO);
		empleado.setPuesto("Gerente");
		empleado.setEstado(true);
	}

	@Test
	@DisplayName("getEmployeeAll retorna la lista de empleados")
	void getEmployeeAll_ok() {
		when(employeeRepository.allEmployees()).thenReturn(Arrays.asList(empleadoResponse));

		List<EmpleadoResponse> resultado = employeeService.getEmployeeAll();

		assertEquals(1, resultado.size());
		assertEquals("Concep", resultado.get(0).getPrimerNombre());
		verify(employeeRepository).allEmployees();
	}

	@Test
	@DisplayName("getEmployeeAll lanza NoSuchElementException cuando no hay empleados")
	void getEmployeeAll_empty() {
		when(employeeRepository.allEmployees()).thenReturn(Collections.emptyList());

		NoSuchElementException ex = assertThrows(NoSuchElementException.class,
				() -> employeeService.getEmployeeAll());

		assertEquals(Enumemployee.SIN_EMPLEADOS.getDescription(), ex.getMessage());
	}

	@Test
	@DisplayName("getEmployee retorna el empleado por id")
	void getEmployee_ok() {
		when(employeeRepository.getEmployee(1)).thenReturn(Optional.of(empleadoResponse));

		EmpleadoResponse resultado = employeeService.getEmployee(1);

		assertNotNull(resultado);
		assertEquals(1, resultado.getIdEmpleado());
		verify(employeeRepository).getEmployee(1);
	}

	@Test
	@DisplayName("getEmployee lanza NoSuchElementException cuando el id es null")
	void getEmployee_idNull() {
		NoSuchElementException ex = assertThrows(NoSuchElementException.class,
				() -> employeeService.getEmployee(null));

		assertEquals(Enumemployee.ID_EMPLEADO_NULL.getDescription(), ex.getMessage());
		verify(employeeRepository, never()).getEmployee(any());
	}

	@Test
	@DisplayName("getEmployee lanza NoSuchElementException cuando el empleado no existe")
	void getEmployee_notFound() {
		when(employeeRepository.getEmployee(99)).thenReturn(Optional.empty());

		NoSuchElementException ex = assertThrows(NoSuchElementException.class,
				() -> employeeService.getEmployee(99));

		assertTrue(ex.getMessage().contains(Enumemployee.EMPLEADO_NO_EXISTE.getDescription()));
	}

	@Test
	@DisplayName("saveEmployees setea fechaAlta y estado por defecto")
	void saveEmployees_ok() {
		SaveEmployeesRequest request = new SaveEmployeesRequest();
		EmployeesRequest employeesRequest = new EmployeesRequest();
		employeesRequest.setPrimerNombre("Ana");
		employeesRequest.setApellidoPaterno("Lopez");
		employeesRequest.setEdad(25);
		employeesRequest.setSexo(EnumSexo.FEMENINO);
		employeesRequest.setFechaNacimiento(new Date());
		employeesRequest.setPuesto("Analista");
		request.setEmpleados(Collections.singletonList(employeesRequest));

		Empleado entidad = new Empleado();
		entidad.setPrimerNombre("Ana");
		entidad.setEstado(null);

		when(employeeMapper.requestsToEntities(anyList())).thenReturn(Collections.singletonList(entidad));
		when(employeeRepository.saveEmployees(anyList()))
				.thenReturn(Collections.singletonList(empleadoResponse));

		List<EmpleadoResponse> resultado = employeeService.saveEmployees(request);

		assertEquals(1, resultado.size());
		assertNotNull(entidad.getFechaAlta());
		assertTrue(entidad.getEstado());
		verify(employeeRepository).saveEmployees(anyList());
	}

	@Test
	@DisplayName("saveEmployees conserva el estado cuando ya viene informado")
	void saveEmployees_estadoYaInformado() {
		SaveEmployeesRequest request = new SaveEmployeesRequest();
		EmployeesRequest employeesRequest = new EmployeesRequest();
		employeesRequest.setEstado(false);
		request.setEmpleados(Collections.singletonList(employeesRequest));

		Empleado entidad = new Empleado();
		entidad.setEstado(false);

		when(employeeMapper.requestsToEntities(anyList())).thenReturn(Collections.singletonList(entidad));
		when(employeeRepository.saveEmployees(anyList()))
				.thenReturn(Collections.singletonList(empleadoResponse));

		employeeService.saveEmployees(request);

		assertEquals(false, entidad.getEstado());
	}

	@Test
	@DisplayName("updateEmployee actualiza un empleado existente")
	void updateEmployee_ok() {
		UpdateEmployeesRequest request = new UpdateEmployeesRequest();
		request.setPuesto("Gerente");

		when(employeeRepository.getEmployee(1)).thenReturn(Optional.of(empleadoResponse));
		when(employeeMapper.domainToEntity(empleadoResponse)).thenReturn(empleado);
		when(employeeRepository.updateEmployees(empleado)).thenReturn(empleadoResponse);

		EmpleadoResponse resultado = employeeService.updateEmployee(1, request);

		assertNotNull(resultado);
		verify(employeeMapper).updateEntity(request, empleado);
		verify(employeeRepository).updateEmployees(empleado);
	}

	@Test
	@DisplayName("updateEmployee lanza NoSuchElementException cuando el empleado no existe")
	void updateEmployee_notFound() {
		when(employeeRepository.getEmployee(99)).thenReturn(Optional.empty());

		assertThrows(NoSuchElementException.class,
				() -> employeeService.updateEmployee(99, new UpdateEmployeesRequest()));

		verify(employeeRepository, never()).updateEmployees(any());
	}

	@Test
	@DisplayName("deleteEmployee elimina un empleado existente")
	void deleteEmployee_ok() {
		when(employeeRepository.getEmployee(1)).thenReturn(Optional.of(empleadoResponse));

		employeeService.deleteEmployee(1);

		verify(employeeRepository).delete(1);
	}

	@Test
	@DisplayName("deleteEmployee lanza NoSuchElementException cuando el empleado no existe")
	void deleteEmployee_notFound() {
		when(employeeRepository.getEmployee(99)).thenReturn(Optional.empty());

		assertThrows(NoSuchElementException.class, () -> employeeService.deleteEmployee(99));

		verify(employeeRepository, never()).delete(any());
	}

	@Test
	@DisplayName("searchEmployees retorna coincidencias por nombre")
	void searchEmployees_ok() {
		when(employeeRepository.searchEmployees("Concep"))
				.thenReturn(Collections.singletonList(empleadoResponse));

		List<EmpleadoResponse> resultado = employeeService.searchEmployees("Concep");

		assertEquals(1, resultado.size());
		verify(employeeRepository).searchEmployees("Concep");
	}

	@Test
	@DisplayName("searchEmployees lanza NoSuchElementException sin coincidencias")
	void searchEmployees_sinCoincidencias() {
		when(employeeRepository.searchEmployees(eq("Xyz"))).thenReturn(Collections.emptyList());

		NoSuchElementException ex = assertThrows(NoSuchElementException.class,
				() -> employeeService.searchEmployees("Xyz"));

		assertTrue(ex.getMessage()
				.contains(Enumemployee.SIN_COINCIDENCIAS_EMPLEADOS.getDescription()));
	}
}
