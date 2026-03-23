package com.ejercicio.domain.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ejercicio.domain.entity.Direccion;

public interface DireccionRepository extends JpaRepository<Direccion, Long>{

	Optional<Direccion> findByDni(String dni);
	
}
