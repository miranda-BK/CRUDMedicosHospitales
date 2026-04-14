package com.mx.MedHos.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.MedHos.dominio.Hospitales;

public interface IHospitalesDao extends JpaRepository<Hospitales, Integer>{
	
	Hospitales findByNombreIgnoreCase(String nombre);

}
