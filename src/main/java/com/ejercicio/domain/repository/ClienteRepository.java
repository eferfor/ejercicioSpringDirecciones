package com.ejercicio.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ejercicio.domain.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long>{

	Cliente findByDni(String dni);
	
}
