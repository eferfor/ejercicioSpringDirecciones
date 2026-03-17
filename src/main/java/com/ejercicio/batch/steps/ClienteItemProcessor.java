package com.ejercicio.batch.steps;

import org.jspecify.annotations.Nullable;
import org.springframework.batch.infrastructure.item.ItemProcessor;

import com.ejercicio.domain.entity.Cliente;

public class ClienteItemProcessor implements ItemProcessor<Cliente, Cliente>{

	@Override
	public @Nullable Cliente process(Cliente item) throws Exception {
		
		
		
		return null;
	}

}
