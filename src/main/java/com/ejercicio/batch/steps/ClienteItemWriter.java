package com.ejercicio.batch.steps;

import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;

import com.ejercicio.batch.dto.ClienteDTOCompleto;
import com.ejercicio.domain.entity.Cliente;
import com.ejercicio.service.IClienteService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ClienteItemWriter implements ItemWriter<ClienteDTOCompleto>{
	
	@Autowired
	private IClienteService clienteService;
	
	
	@Override
	public void write(Chunk<? extends ClienteDTOCompleto> chunk) throws Exception {
		
		chunk.forEach(cliente -> {
			Cliente clienteFinal = new Cliente();
			clienteFinal.setId(cliente.cliente().getId());
			clienteFinal.setDni(cliente.cliente().getDni());
			clienteFinal.setNombre(cliente.cliente().getNombre());
			clienteFinal.setEmail(cliente.cliente().getEmail());
			clienteFinal.setDireccion(cliente.direccion());
			clienteFinal.setCodigoPostal(cliente.codigoPostal());
			clienteService.guardarCliente(clienteFinal);
		});
		
	}

}
