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
		
		// Para mostrar en el log
		//chunk.forEach(cliente -> cliente.toString());
		
		// TODO: si la dirección no es válida, marcarlo en el log 
		
		//clienteService.guardarTodos(new ArrayList<>(chunk.getItems()));
		
		chunk.forEach(cliente -> {
			if(cliente.getNombre() == "Ana Lopez") {
				cliente.setDireccion(null);
				cliente.setCodigoPostal(00000);
				clienteService.
			}
		});
		
	}

}
