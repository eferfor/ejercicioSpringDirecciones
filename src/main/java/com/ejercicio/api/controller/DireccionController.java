package com.ejercicio.api.controller;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ejercicio.api.dto.CrearDireccionDTO;
import com.ejercicio.api.dto.DireccionDTO;
import com.ejercicio.service.IDireccionService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/direcciones")
@Tag(name = "Direcciones", description = "Direcciones de los clientes")
public class DireccionController {
	
	@Autowired
	private IDireccionService dirService;
	
	
	// GET todos
	@ApiResponses({
		@ApiResponse(responseCode = "200",
				content = {@Content(mediaType = "application/json",
				schema = @Schema(implementation = DireccionDTO.class))}),
		@ApiResponse(responseCode = "204",
		content = @Content),
	})
	@Operation(summary = "Obtener la lista de direcciones de clientes")
	@GetMapping
	public ResponseEntity<List<DireccionDTO>> listarDirecciones(){
		try{
			return ResponseEntity.ok(dirService.listarDirecciones());
		}catch(Exception e) {
			return ResponseEntity.noContent().build();
		}
	}
	
	// GET por id
	@ApiResponses({
		@ApiResponse(responseCode = "200",
				content = {@Content(mediaType = "application/json",
				schema = @Schema(implementation = DireccionDTO.class))}),
		@ApiResponse(responseCode = "404",
		content = @Content,
		description = "Dirección no encontrada"),
	})
	@Operation(summary = "Obtener la dirección de un cliente específico")
	@GetMapping("/{id}")
	public ResponseEntity<DireccionDTO> detalleDireccion(@PathVariable Long id){
		try {
			return ResponseEntity.ok(dirService.listarDireccionDetalle(id));
		}catch(Exception e) {
			return ResponseEntity.notFound().build();
		}
		
	}
	
	// POST crear
	@ApiResponses({
		@ApiResponse(responseCode = "201",
				content = {@Content(mediaType = "application/json",
				schema = @Schema(implementation = DireccionDTO.class))}),
		@ApiResponse(responseCode = "400",
		content = @Content,
		description = "Error en la creación"),
	})
	@Operation(summary = "Crear dirección")
	@PostMapping
	public ResponseEntity<DireccionDTO> crearDireccion(@RequestBody CrearDireccionDTO dto){
		DireccionDTO creado = dirService.crearDireccion(dto);
		return ResponseEntity.created(URI.create("/api/direcciones" + creado.getId())).body(creado);
	}
	
	// PUT actualizar
	@ApiResponses({
		@ApiResponse(responseCode = "200",
				content = {@Content(mediaType = "application/json",
				schema = @Schema(implementation = DireccionDTO.class))}),
		@ApiResponse(responseCode = "400",
		content = @Content,
		description = "Error en la actualización"),
	})
	@Operation(summary = "Actualizar dirección")
	@PutMapping("/{id}")
	public ResponseEntity<DireccionDTO> actualizarDireccion(@PathVariable Long id, @RequestBody DireccionDTO dto){
		try {
			return ResponseEntity.ok(dirService.actualizarDireccion(id, dto));
		}catch(Exception e) {
			return ResponseEntity.notFound().build();
		}
		
	}
	
	// DELETE borrar
	@ApiResponses({
		@ApiResponse(responseCode = "200",
				content = {@Content(mediaType = "application/json",
				schema = @Schema(implementation = DireccionDTO.class))}),
		@ApiResponse(responseCode = "404",
		content = @Content,
		description = "Dirección no encontrada"),
	})
	@Operation(summary = "Borrar dirección")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> borrarDireccion(@PathVariable Long id){
		try {
			dirService.borrarDireccion(id);
		}catch(Exception e) {
			return ResponseEntity.notFound().build();
		}
		
		return ResponseEntity.noContent().build();
	}

}
