package com.ejercicio.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Entity
public class Cliente {

	@Id
	// @GeneratedValue(strategy = GenerationType.IDENTITY)
	// El ID ya viene dado en el CSV
	private Long id;
	
	@NotNull @NotEmpty
	private String dni;
	
	@NotNull @NotEmpty
	private String nombre;
	
	@NotNull @NotEmpty
	@Email
	private String email;
	
	@NotNull @NotEmpty
	private String direccion;
	
	@NotNull
	@Column(name = "codigo_postal")
	private int codigoPostal;
}
