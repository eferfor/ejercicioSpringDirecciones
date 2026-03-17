package com.ejercicio.service;

import java.util.List;
import java.util.Optional;

import com.ejercicio.api.dto.CrearDireccionDTO;
import com.ejercicio.api.dto.DireccionDTO;

public interface IDireccionService {

	List<DireccionDTO> listarDirecciones();
	DireccionDTO listarDireccionDetalle(Long id);
	DireccionDTO crearDireccion(CrearDireccionDTO clienteDTO);
	DireccionDTO actualizarDireccion(Long id, DireccionDTO clienteDTO);
	void borrarDireccion(Long id);
	
	// Para la búsqueda en el batch processor
	public Optional<DireccionDTO> buscarDireccionPorId(Long id);
	
}
