package com.ejercicio.batch.steps;

import org.jspecify.annotations.Nullable;
import org.springframework.batch.infrastructure.item.ItemProcessor;

import com.ejercicio.domain.entity.Cliente;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ClienteItemProcessor implements ItemProcessor<Cliente, Cliente>{

	@Override
	public @Nullable Cliente process(Cliente item) throws Exception {
		
		// log.info("Paso por processor");
		
		return item;
	}

}
