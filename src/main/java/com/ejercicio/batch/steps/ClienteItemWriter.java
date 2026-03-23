package com.ejercicio.batch.steps;

import java.util.ArrayList;

import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;

import com.ejercicio.domain.entity.Cliente;
import com.ejercicio.service.IClienteService;
import com.ejercicio.service.IDireccionService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ClienteItemWriter implements ItemWriter<Cliente>{
	
	@Autowired
	private IClienteService clienteService;
	
	@Autowired
	private IDireccionService direccionService;
	
	@Override
	public void write(Chunk<? extends Cliente> chunk) throws Exception {
		
		chunk.forEach(cliente -> {
			String dirActual = direccionService.buscarDireccionPorDni(cliente.getDni()).get().getDireccion();
			int cpActual = direccionService.buscarDireccionPorDni(cliente.getDni()).get().getCodigoPostal();
			cliente.setDireccion(dirActual);
			cliente.setCodigoPostal(cpActual);
			clienteService.guardarCliente(cliente);
		});
		
	}

}
