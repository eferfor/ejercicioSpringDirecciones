package com.ejercicio.batch.dto;

import com.ejercicio.domain.entity.Cliente;

public record ClienteDTOCompleto (Cliente cliente, String direccion, Integer codigoPostal) {}
