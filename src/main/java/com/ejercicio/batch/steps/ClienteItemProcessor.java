package com.ejercicio.batch.steps;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.jspecify.annotations.Nullable;
import org.springframework.batch.core.listener.StepExecutionListener;
import org.springframework.batch.core.step.StepExecution;
import org.springframework.batch.infrastructure.item.ItemProcessor;

import com.ejercicio.batch.consumingRest.DireccionDTOPeticion;
import com.ejercicio.batch.consumingRest.DireccionesClient;
import com.ejercicio.batch.dto.ClienteDTOCompleto;
import com.ejercicio.domain.entity.Cliente;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ClienteItemProcessor implements ItemProcessor<Cliente, ClienteDTOCompleto>, StepExecutionListener{

	private final DireccionesClient client;
	private Map<String, DireccionDTOPeticion> dirPorDni;
	
	public ClienteItemProcessor(DireccionesClient client) {
		this.client = client;
	}
	
	
	@Override
	public void beforeStep(StepExecution stepExecution) {
		List<DireccionDTOPeticion> direcciones = client.listarDirecciones();
		this.dirPorDni = direcciones.stream()
				.collect(Collectors.toMap(
						DireccionDTOPeticion::dni,
						Function.identity(),
						(a, b) -> b
				));
	}
	
	
	@Override
	public @Nullable ClienteDTOCompleto process(Cliente item) throws Exception {
		
		try {
			DireccionDTOPeticion dir = dirPorDni.get(item.getDni());
			
			if(dir == null) {
				log.info("Dirección de " + item.getNombre() + " no encontrada");
				return null;
			}
			
			log.info("Dirección de " + item.getNombre() + " encontrada");
			return new ClienteDTOCompleto(item, dir.direccion(), dir.codigoPostal());
			
		}catch(Exception e) {
			return null;
		}
		
	}

}
