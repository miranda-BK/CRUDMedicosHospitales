package com.mx.MedHos.service;

import java.util.List;

import com.mx.MedHos.dominio.Hospitales;

public interface IHospitalesService {
	
	Hospitales guardar(Hospitales hospital);
	
	Hospitales editar(Hospitales hospital);
	
	Hospitales buscar(int id);
	
	void eliminar(int id);
	
	List<Hospitales> listar();
	
	Hospitales buscarPorNombre(String nombre);

}
