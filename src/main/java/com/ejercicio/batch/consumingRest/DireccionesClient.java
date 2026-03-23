package com.ejercicio.batch.consumingRest;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class DireccionesClient {
	
	private final RestClient restClient;
	
	public DireccionesClient(RestClient restClient) {
		this.restClient = restClient;
	}
	
	public List<DireccionDTOPeticion> listarDirecciones(){
		return restClient.get()
				.uri("/api/direcciones")
				.retrieve()
				.body(new ParameterizedTypeReference<List<DireccionDTOPeticion>>() {});
	}
	
	
	
}
