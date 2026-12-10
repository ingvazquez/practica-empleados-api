package com.practica.examen.persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.practica.examen.domain.dto.response.EmpleadoResponse;
import com.practica.examen.persistence.crud.EmpleadoCrudRepository;
import com.practica.examen.persistence.entity.Empleado;
import com.practica.examen.persistence.mapper.EmployeeMapper;
import com.practica.examen.web.enums.EnumSexo;

@ExtendWith(MockitoExtension.class)
class EmpleadoRepositoryTest {

	@Mock
	private EmpleadoCrudRepository empleadoCrudRepository;

	@Mock
	private EmployeeMapper employeeMapper;

	@InjectMocks
	private EmpleadoRepository empleadoRepository;

	private Empleado empleado;
	private EmpleadoResponse empleadoResponse;

	@BeforeEach
	void setUp() {
		empleado = new Empleado();
		empleado.setIdEmpleado(1);
		empleado.setPrimerNombre("Concep");
		empleado.setApellidoPaterno("Vazquez");
		empleado.setEdad(30);
		empleado.setSexo(EnumSexo.MASCULINO);
		empleado.setPuesto("Desarrollador");
		empleado.setEstado(true);

		empleadoResponse = new EmpleadoResponse();
		empleadoResponse.setIdEmpleado(1);
		empleadoResponse.setPrimerNombre("Concep");
		empleadoResponse.setApellidoPaterno("Vazquez");
	}

	@Test
	@DisplayName("allEmployees retorna todos los empleados mapeados")
	void allEmployees_ok() {
		when(empleadoCrudRepository.findAll()).thenReturn(Collections.singletonList(empleado));
		when(employeeMapper.entitysToDomains(anyList()))
				.thenReturn(Collections.singletonList(empleadoResponse));

		List<EmpleadoResponse> resultado = empleadoRepository.allEmployees();

		assertEquals(1, resultado.size());
		verify(empleadoCrudRepository).findAll();
		verify(employeeMapper).entitysToDomains(anyList());
	}

	@Test
	@DisplayName("getEmployee retorna el empleado cuando existe")
	void getEmployee_ok() {
		when(empleadoCrudRepository.findById(1)).thenReturn(Optional.of(empleado));
		when(employeeMapper.entityToDomain(empleado)).thenReturn(empleadoResponse);

		Optional<EmpleadoResponse> resultado = empleadoRepository.getEmployee(1);

		assertTrue(resultado.isPresent());
		assertEquals(1, resultado.get().getIdEmpleado());
	}

	@Test
	@DisplayName("getEmployee retorna Optional vacio cuando no existe")
	void getEmployee_notFound() {
		when(empleadoCrudRepository.findById(99)).thenReturn(Optional.empty());

		Optional<EmpleadoResponse> resultado = empleadoRepository.getEmployee(99);

		assertTrue(resultado.isEmpty());
	}

	@Test
	@DisplayName("saveEmployees guarda y retorna los empleados mapeados")
	void saveEmployees_ok() {
		when(empleadoCrudRepository.saveAll(anyList())).thenReturn(Collections.singletonList(empleado));
		when(employeeMapper.entitysToDomains(anyList()))
				.thenReturn(Collections.singletonList(empleadoResponse));

		List<EmpleadoResponse> resultado = empleadoRepository
				.saveEmployees(Collections.singletonList(empleado));

		assertEquals(1, resultado.size());
		verify(empleadoCrudRepository).saveAll(anyList());
	}

	@Test
	@DisplayName("updateEmployees guarda la entidad y retorna el dominio")
	void updateEmployees_ok() {
		when(empleadoCrudRepository.save(any(Empleado.class))).thenReturn(empleado);
		when(employeeMapper.entityToDomain(empleado)).thenReturn(empleadoResponse);

		EmpleadoResponse resultado = empleadoRepository.updateEmployees(empleado);

		assertNotNull(resultado);
		verify(empleadoCrudRepository).save(empleado);
	}

	@Test
	@DisplayName("delete invoca deleteById del crud repository")
	void delete_ok() {
		empleadoRepository.delete(1);

		verify(empleadoCrudRepository).deleteById(1);
	}

	@Test
	@DisplayName("searchEmployees busca por nombre ignorando mayusculas")
	void searchEmployees_ok() {
		when(empleadoCrudRepository.findByPrimerNombreContainingIgnoreCase("Concep"))
				.thenReturn(Collections.singletonList(empleado));
		when(employeeMapper.entitysToDomains(anyList()))
				.thenReturn(Collections.singletonList(empleadoResponse));

		List<EmpleadoResponse> resultado = empleadoRepository.searchEmployees("Concep");

		assertEquals(1, resultado.size());
		verify(empleadoCrudRepository).findByPrimerNombreContainingIgnoreCase("Concep");
	}
}
