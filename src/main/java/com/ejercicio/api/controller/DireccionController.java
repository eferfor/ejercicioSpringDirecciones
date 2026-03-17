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
	})
	@Operation(summary = "Obtener la lista de direcciones de clientes")
	@GetMapping
	public ResponseEntity<List<DireccionDTO>> listarDirecciones(){
		return ResponseEntity.ok(dirService.listarDirecciones());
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
		return ResponseEntity.ok(dirService.listarDireccionDetalle(id));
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
	public ResponseEntity<DireccionDTO> crearDireccion(@RequestBody DireccionDTO dto){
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
	@PutMapping
	public ResponseEntity<DireccionDTO> actualizarDireccion(@PathVariable Long id, @RequestBody DireccionDTO dto){
		return ResponseEntity.ok(dirService.actualizarDireccion(id, dto));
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
	@DeleteMapping
	public ResponseEntity<Void> borrarDireccion(@PathVariable Long id){
		dirService.borrarDireccion(id);
		return ResponseEntity.ok(null);
	}

}
