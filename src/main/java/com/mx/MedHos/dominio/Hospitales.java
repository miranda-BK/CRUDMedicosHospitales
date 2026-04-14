package com.mx.MedHos.dominio;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "HOSPITALES_DB")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
public class Hospitales {

	@Id
	private Integer idHospital;
	private String nombre;
	@Getter(AccessLevel.NONE)
	@Setter(AccessLevel.NONE)
	@OneToMany(mappedBy = "hospital", cascade = CascadeType.ALL)
	List<Medicos> lista = new ArrayList<>(); 
}
