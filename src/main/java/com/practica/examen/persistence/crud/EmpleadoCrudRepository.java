package com.practica.examen.persistence.crud;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.practica.examen.persistence.entity.Empleado;

public interface EmpleadoCrudRepository extends CrudRepository<Empleado, Integer> {

	List<Empleado> findByPrimerNombreContainingIgnoreCase(String nombre);
}
