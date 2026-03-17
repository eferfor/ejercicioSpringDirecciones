package com.ejercicio.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ejercicio.api.mapper.Mapper;
import com.ejercicio.domain.entity.Cliente;
import com.ejercicio.domain.entity.Direccion;
import com.ejercicio.domain.repository.ClienteRepository;
import com.ejercicio.exception.NotFoundExceptionAPI;

@Service
public class ClienteService implements IClienteService{

	@Autowired
	private ClienteRepository repo;
	
	@Override
	public Iterable<Cliente> guardarTodos(List<Cliente> listaClientes) {
		return repo.saveAll(listaClientes);
	}
	
	@Override
	public Cliente guardarCliente(Cliente cliente) {
		return repo.save(cliente);
	}
	

}
