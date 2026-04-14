package com.mx.MedHos.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.MedHos.dominio.Medicos;
import com.mx.MedHos.service.IMedicosService;


@RestController
@RequestMapping("Medicos")
public class MedicosController {
	
	private final IMedicosService service;

	public MedicosController(IMedicosService service) {
		this.service = service;
	}
	
	@GetMapping("listar")
	public ResponseEntity<?> listar(){
		return ResponseEntity.status(HttpStatus.OK).body(service.listar());
	}
	
	@PostMapping("guardar")
	public ResponseEntity<?> guardar(@RequestBody Medicos medico){
		return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(medico));
	}
	
	@GetMapping("buscar/{id}")
	public ResponseEntity<?> buscar(@PathVariable int id){
		return ResponseEntity.status(HttpStatus.OK).body(service.buscar(id));
	}
	
	@PutMapping("editar")
	public ResponseEntity<?> editar(@RequestBody Medicos medico){
		return ResponseEntity.status(HttpStatus.OK).body(service.editar(medico));
	}
	
	@DeleteMapping("eliminar/{id}")
	public ResponseEntity<?> eliminar(@PathVariable int id){
		service.eliminar(id);
		return ResponseEntity.status(HttpStatus.OK).body("Eliminacion exitosa!");
	}
	
	@GetMapping("buscar-nombre/{nombre}")
	public ResponseEntity<?> buscarPorNombre(@PathVariable String nombre){
		return ResponseEntity.status(HttpStatus.OK).body(service.buscarPorNombre(nombre));
	}
	
	@GetMapping("buscar-esp/{esp}")
	public ResponseEntity<?> buscarPorEsp(@PathVariable String esp){
		return ResponseEntity.status(HttpStatus.OK).body(service.bucarPorEsp(esp)); 
	}
}
