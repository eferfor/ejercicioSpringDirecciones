package com.ejercicio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ejercicio.api.dto.CrearDireccionDTO;
import com.ejercicio.api.dto.DireccionDTO;
import com.ejercicio.api.mapper.Mapper;
import com.ejercicio.domain.entity.Direccion;
import com.ejercicio.domain.repository.DireccionRepository;
import com.ejercicio.exception.NotFoundExceptionAPI;

@Service
public class DireccionService implements IDireccionService{
	
	@Autowired
	private DireccionRepository repo;

	@Override
	public List<DireccionDTO> listarDirecciones() {
		return repo.findAll().stream().map(Mapper::toDTO).toList();
	}

	@Override
	public DireccionDTO listarDireccionDetalle(Long id) {
		Direccion dir = repo.findById(id)
				.orElseThrow(() -> new NotFoundExceptionAPI("Dirección no encontrada"));
		return Mapper.toDTO(dir);
	}

	@Override
	public DireccionDTO crearDireccion(CrearDireccionDTO dirDTO) {
		var dir = Direccion.builder()
				.dni(dirDTO.getDni())
				.direccion(dirDTO.getDireccion())
				.codigoPostal(dirDTO.getCodigoPostal())
				.build();
		
		return Mapper.toDTO(repo.save(dir));
	}

	@Override
	public DireccionDTO actualizarDireccion(Long id, DireccionDTO dirDTO) {
		Direccion dir = repo.findById(id)
				.orElseThrow(() -> new NotFoundExceptionAPI("Dirección no encontrada"));
		
		dir.setDni(dirDTO.getDni());
		dir.setDireccion(dirDTO.getDireccion());
		dir.setCodigoPostal(dirDTO.getCodigoPostal());
		
		return Mapper.toDTO(repo.save(dir));
	}

	@Override
	public void borrarDireccion(Long id) {
		if(!repo.existsById(id)) {
			throw new NotFoundExceptionAPI("Dirección no encontrada");
		}
		
		repo.deleteById(id);
	}
	
	public Optional<DireccionDTO> buscarDireccionPorDni(String dni){
		return repo.findByDni(dni).map(Mapper::toDTO);
	}

}
