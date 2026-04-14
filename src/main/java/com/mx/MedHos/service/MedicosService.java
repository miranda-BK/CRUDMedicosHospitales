package com.mx.MedHos.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.mx.MedHos.dao.IMedicosDao;
import com.mx.MedHos.dominio.Medicos;

@Service
public class MedicosService implements IMedicosService {
	
	private final IMedicosDao dao;
	
	public MedicosService(IMedicosDao dao) {
		this.dao = dao;
	}

	@Override
	public Medicos guardar(Medicos medico) {
		return dao.save(medico);
	}

	@Override
	public Medicos editar(Medicos medico) {
		return dao.save(medico);
	}

	@Override
	public Medicos buscar(int id) {
		return dao.findById(id).orElse(null);
	}

	@Override
	public void eliminar(int id) {
		dao.deleteById(id);
	}

	@Override
	public List<Medicos> listar() {
		return dao.findAll(Sort.by(Sort.Direction.ASC, "id"));
	}

	@Override
	public Medicos buscarPorNombre(String nombre) {
		return dao.findByNombreIgnoreCase(nombre);
	}

	@Override
	public List<Medicos> bucarPorEsp(String esp) {
		return dao.buscarPorEspecialidad(esp);
	}

}
