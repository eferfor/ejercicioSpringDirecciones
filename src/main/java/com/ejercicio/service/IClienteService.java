package com.ejercicio.service;

import java.util.List;

import com.ejercicio.domain.entity.Cliente;

public interface IClienteService {
	
	Iterable<Cliente> guardarTodos(List<Cliente> listaClientes);
	
	public Cliente guardarCliente(Cliente cliente);

}
