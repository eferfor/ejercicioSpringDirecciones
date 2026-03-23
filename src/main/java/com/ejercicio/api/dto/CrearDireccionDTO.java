package com.ejercicio.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class CrearDireccionDTO {
	private String dni;
	private String direccion;
	private int codigoPostal;
}
