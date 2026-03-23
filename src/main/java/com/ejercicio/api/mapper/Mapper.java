package com.ejercicio.api.mapper;

import com.ejercicio.api.dto.DireccionDTO;
import com.ejercicio.domain.entity.Direccion;

public class Mapper {

	// Direccion a DireccionDTO
	public static DireccionDTO toDTO(Direccion c) {
		if(c == null) return null;
		
		return DireccionDTO.builder()
				.id(c.getId())
				.dni(c.getDni())
				.direccion(c.getDireccion())
				.codigoPostal(c.getCodigoPostal())
				.build();
	}
	
}
