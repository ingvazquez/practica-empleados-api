package com.practica.examen.web.controller;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.Collections;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.practica.examen.domain.dto.response.EmpleadoResponse;
import com.practica.examen.domain.service.EmployeeService;
import com.practica.examen.web.config.RestExceptionHandler;

@ExtendWith(MockitoExtension.class)
class EmployeeControllerTest {

	private MockMvc mockMvc;

	@Mock
	private EmployeeService employeeService;

	@InjectMocks
	private EmployeeController employeeController;

	private EmpleadoResponse empleadoResponse;

	@BeforeEach
	void setUp() {
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());

		RestExceptionHandler exceptionHandler = new RestExceptionHandler();
		org.springframework.test.util.ReflectionTestUtils.setField(exceptionHandler, "objectMapper", objectMapper);

		mockMvc = MockMvcBuilders.standaloneSetup(employeeController)
				.setControllerAdvice(exceptionHandler)
				.setMessageConverters(new MappingJackson2HttpMessageConverter(objectMapper))
				.build();

		empleadoResponse = new EmpleadoResponse();
		empleadoResponse.setIdEmpleado(1);
		empleadoResponse.setPrimerNombre("Concep");
		empleadoResponse.setApellidoPaterno("Vazquez");
		empleadoResponse.setEdad(30);
		empleadoResponse.setPuesto("Desarrollador");
		empleadoResponse.setEstado(true);
	}

	@Test
	@DisplayName("GET /employees retorna 200 con la lista de empleados")
	void findAllEmployees_ok() throws Exception {
		when(employeeService.getEmployeeAll()).thenReturn(Arrays.asList(empleadoResponse));

		mockMvc.perform(get("/employees"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.success").value(true))
				.andExpect(jsonPath("$.data", hasSize(1)))
				.andExpect(jsonPath("$.data[0].primerNombre").value("Concep"));
	}

	@Test
	@DisplayName("GET /employees/{id} retorna 200 con el empleado")
	void getEmployeeForId_ok() throws Exception {
		when(employeeService.getEmployee(1)).thenReturn(empleadoResponse);

		mockMvc.perform(get("/employees/1"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.success").value(true))
				.andExpect(jsonPath("$.data.idEmpleado").value(1));
	}

	@Test
	@DisplayName("GET /employees/{id} retorna 400 cuando el empleado no existe")
	void getEmployeeForId_notFound() throws Exception {
		when(employeeService.getEmployee(99))
				.thenThrow(new NoSuchElementException("No se encontro el empleado con el id:99"));

		mockMvc.perform(get("/employees/99"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.success").value(false));
	}

	@Test
	@DisplayName("POST /employees retorna 201 con los empleados creados")
	void saveEmployees_ok() throws Exception {
		when(employeeService.saveEmployees(any())).thenReturn(Collections.singletonList(empleadoResponse));

		String body = "{\"empleados\":[{\"primerNombre\":\"Concep\",\"apellidoPaterno\":\"Vazquez\","
				+ "\"edad\":30,\"sexo\":\"MASCULINO\",\"fechaNacimiento\":\"15-05-1995\","
				+ "\"puesto\":\"Desarrollador\"}]}";

		mockMvc.perform(post("/employees")
				.contentType(MediaType.APPLICATION_JSON)
				.content(body))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.success").value(true))
				.andExpect(jsonPath("$.data", hasSize(1)));
	}

	@Test
	@DisplayName("POST /employees retorna 400 cuando la lista esta vacia")
	void saveEmployees_listaVacia() throws Exception {
		String body = "{\"empleados\":[]}";

		mockMvc.perform(post("/employees")
				.contentType(MediaType.APPLICATION_JSON)
				.content(body))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.success").value(false));
	}

	@Test
	@DisplayName("POST /employees retorna 400 cuando falta un campo obligatorio")
	void saveEmployees_campoObligatorioFaltante() throws Exception {
		String body = "{\"empleados\":[{\"apellidoPaterno\":\"Vazquez\",\"edad\":30,"
				+ "\"sexo\":\"MASCULINO\",\"fechaNacimiento\":\"15-05-1995\",\"puesto\":\"Dev\"}]}";

		mockMvc.perform(post("/employees")
				.contentType(MediaType.APPLICATION_JSON)
				.content(body))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.success").value(false));
	}

	@Test
	@DisplayName("PUT /employees/{id} retorna 200 con el empleado actualizado")
	void updateEmployee_ok() throws Exception {
		when(employeeService.updateEmployee(eq(1), any())).thenReturn(empleadoResponse);

		mockMvc.perform(put("/employees/1")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"puesto\":\"Gerente\"}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.success").value(true))
				.andExpect(jsonPath("$.data.idEmpleado").value(1));
	}

	@Test
	@DisplayName("DELETE /employees/{id} retorna 200")
	void deleteEmployee_ok() throws Exception {
		doNothing().when(employeeService).deleteEmployee(1);

		mockMvc.perform(delete("/employees/1"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.success").value(true));
	}

	@Test
	@DisplayName("DELETE /employees/{id} retorna 400 cuando el empleado no existe")
	void deleteEmployee_notFound() throws Exception {
		doThrow(new NoSuchElementException("No se encontro el empleado con el id:99"))
				.when(employeeService).deleteEmployee(99);

		mockMvc.perform(delete("/employees/99"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.success").value(false));
	}

	@Test
	@DisplayName("GET /employees/search retorna 200 con coincidencias")
	void searchEmployees_ok() throws Exception {
		when(employeeService.searchEmployees("Concep"))
				.thenReturn(Collections.singletonList(empleadoResponse));

		mockMvc.perform(get("/employees/search").param("name", "Concep"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.success").value(true))
				.andExpect(jsonPath("$.data", hasSize(1)));
	}
}
