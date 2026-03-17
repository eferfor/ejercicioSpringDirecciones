package com.ejercicio.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ejercicio.domain.entity.Cliente;
import com.ejercicio.domain.repository.ClienteRepository;

@Service
public class ClienteService implements IClienteService{

	@Autowired
	private ClienteRepository repo;
	
	@Override
	public Iterable<Cliente> guardarTodos(List<Cliente> listaClientes) {
		return repo.saveAll(listaClientes);
	}

}
