package com.ejercicio.domain.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
@Entity
public class Direccion {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	//@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	//@Schema(hidden = true)
	private Long id;
	
	@NotNull @NotEmpty
	private String direccion;
	
	@NotNull
	@Column(name = "codigo_postal")
	private int codigoPostal;
}
