package com.ejercicio.batch.steps;

import org.jspecify.annotations.Nullable;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;

import com.ejercicio.domain.entity.Cliente;
import com.ejercicio.service.IDireccionService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ClienteItemProcessor implements ItemProcessor<Cliente, Cliente>{

	@Autowired
	private IDireccionService direccionService;
	
	@Override
	public @Nullable Cliente process(Cliente item) throws Exception {
		
		if(!direccionService.buscarDireccionPorDni(item.getDni()).isEmpty()) {
			log.info("Dirección de " + item.getNombre() + " encontrada");
			return item;
		}else {
			log.info("Dirección de " + item.getNombre() + " no encontrada");
			return null;
		}
	}

}
