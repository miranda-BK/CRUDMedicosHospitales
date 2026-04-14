package com.mx.MedHos.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.mx.MedHos.dao.IHospitalesDao;
import com.mx.MedHos.dominio.Hospitales;

@Service
public class HospitalesService implements IHospitalesService{
	
	private final IHospitalesDao dao;
	
	public HospitalesService(IHospitalesDao dao) {
		this.dao = dao;
	}

	@Override
	public Hospitales guardar(Hospitales hospital) {
		return dao.save(hospital);
	}

	@Override
	public Hospitales editar(Hospitales hospital) {
		return dao.save(hospital);
	}

	@Override
	public Hospitales buscar(int id) {
		return dao.findById(id).orElse(null);
	}

	@Override
	public void eliminar(int id) {
		dao.deleteById(id);
	}

	@Override
	public List<Hospitales> listar() {
		return dao.findAll(Sort.by(Sort.Direction.DESC, "idHospital"));
	}

	@Override
	public Hospitales buscarPorNombre(String nombre) {
		return dao.findByNombreIgnoreCase(nombre);
	}

}
