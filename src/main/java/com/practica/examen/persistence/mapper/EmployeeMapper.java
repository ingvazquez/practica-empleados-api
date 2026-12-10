package com.practica.examen.persistence.mapper;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.practica.examen.domain.dto.request.EmployeesRequest;
import com.practica.examen.domain.dto.request.UpdateEmployeesRequest;
import com.practica.examen.domain.dto.response.EmpleadoResponse;
import com.practica.examen.persistence.entity.Empleado;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    // ENTITY -> DOMAIN (Response)
    @Mappings({
        @Mapping(source = "idEmpleado", target = "idEmpleado"),
        @Mapping(source = "primerNombre", target = "primerNombre"),
        @Mapping(source = "segundoNombre", target = "segundoNombre"),
        @Mapping(source = "apellidoPaterno", target = "apellidoPaterno"),
        @Mapping(source = "apellidoMaterno", target = "apellidoMaterno"),
        @Mapping(source = "edad", target = "edad"),
        @Mapping(source = "sexo", target = "sexo"),
        @Mapping(source = "fechaNacimiento", target = "fechaNacimiento"),
        @Mapping(source = "puesto", target = "puesto"),
        @Mapping(source = "fechaAlta", target = "fechaAlta"),
        @Mapping(source = "estado", target = "estado")
    })
    EmpleadoResponse entityToDomain(Empleado empleadoEntity);


    // DOMAIN (Response) -> ENTITY
    @InheritInverseConfiguration
    Empleado domainToEntity(EmpleadoResponse empleadoResponse);


    // REQUEST -> ENTITY
    @Mappings({
        @Mapping(target = "idEmpleado", ignore = true),
        @Mapping(target = "fechaAlta", ignore = true)
    })
    Empleado requestToEntity(EmployeesRequest empleadoRequest);


    // ENTITY LIST -> RESPONSE LIST
    List<EmpleadoResponse> entitysToDomains(List<Empleado> empleadosEntity);


    // REQUEST LIST -> ENTITY LIST
    List<Empleado> requestsToEntities(List<EmployeesRequest> empleadosRequest);
    
    // REQUEST -> ENTITY
    @Mappings({
        @Mapping(target = "idEmpleado", ignore = true),
        @Mapping(target = "fechaAlta", ignore = true)
    })
    Empleado requestUpdateToEntity(UpdateEmployeesRequest requestUpdate);
    
    
	@BeanMapping(
	    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
	)
    @Mappings({
        @Mapping(target = "idEmpleado", ignore = true),
        @Mapping(target = "fechaAlta", ignore = true)
    })
	void updateEntity(
	    UpdateEmployeesRequest request,
	    @MappingTarget Empleado empleado
	);
}
