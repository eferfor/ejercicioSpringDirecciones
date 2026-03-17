package com.ejercicio.batch.steps;

import java.util.ArrayList;

import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;

import com.ejercicio.domain.entity.Cliente;
import com.ejercicio.service.IClienteService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ClienteItemWriter implements ItemWriter<Cliente>{
	
	@Autowired
	private IClienteService clienteService;
	
	@Override
	public void write(Chunk<? extends Cliente> chunk) throws Exception {
		
		chunk.forEach(cliente -> {
			if(cliente.getId() == 1) {
				log.info("Dirección de " + cliente.getNombre() + " encontrada");
				cliente.setDireccion("abc");
				cliente.setCodigoPostal(123);
				clienteService.guardarCliente(cliente);
			}else {
				log.info("Dirección de " + cliente.getNombre() + " no encontrada");
			}
		});
		
	}

}
