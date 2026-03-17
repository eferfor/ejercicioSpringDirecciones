package com.ejercicio.service;

import java.util.List;

import com.ejercicio.api.dto.DireccionDTO;

public interface IDireccionService {

	List<DireccionDTO> listarDirecciones();
	DireccionDTO listarDireccionDetalle(Long id);
	DireccionDTO crearDireccion(DireccionDTO clienteDTO);
	DireccionDTO actualizarDireccion(Long id, DireccionDTO clienteDTO);
	void borrarDireccion(Long id);
	
}
