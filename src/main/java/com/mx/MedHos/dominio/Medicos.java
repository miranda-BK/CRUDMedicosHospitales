package com.mx.MedHos.dominio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "MEDICOS_DB")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Medicos {
	
	@Id
	@Column(name = "ID_MEDICO")
	private Integer id;
	private String nombre;
	private String especialidad;
	private Integer edad;
	
	//Esta anotacion define el tipo de relacion que habra entre las entidades (Muchos a uno)
	//Muchos medicos pertenecen a un hospital
	//FetchType indica como se van a cargar los datos, EAGER es carga inmediata.
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "hospital") //Define la llave foranera de la tabla
	private Hospitales hospital;
	
}
