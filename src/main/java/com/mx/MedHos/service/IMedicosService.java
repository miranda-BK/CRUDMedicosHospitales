package com.mx.MedHos.service;

import java.util.List;

import com.mx.MedHos.dominio.Medicos;

public interface IMedicosService {
	
	Medicos guardar(Medicos medico);
	
	Medicos editar(Medicos medico);
	
	Medicos buscar(int id);
	
	void eliminar(int id);
	
	List<Medicos> listar();
	
	Medicos buscarPorNombre(String nombre);
	
	List<Medicos> bucarPorEsp(String esp);

}
