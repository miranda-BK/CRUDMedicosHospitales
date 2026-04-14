package com.mx.MedHos.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mx.MedHos.dominio.Medicos;

public interface IMedicosDao extends JpaRepository<Medicos, Integer> {
	
	Medicos findByNombreIgnoreCase(String nombre);
	
	@Query(value = "SELECT * FROM MEDICOS_DB WHERE UPPER(ESPECIALIDAD) = UPPER(:esp)", nativeQuery = true)
	List<Medicos> buscarPorEspecialidad(@Param("esp") String esp);
	
	/*Query es una anotacion de Spring Data JPA que nos permite
	 * escribir consultas personalizadas directamente en el repositorio.*/

}
