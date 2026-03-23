package com.ejercicio.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class DireccionDTO {
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	private Long id;
	private String dni;
	private String direccion;
	private int codigoPostal;
}
