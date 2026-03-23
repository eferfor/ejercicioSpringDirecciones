package com.ejercicio.batch.consumingRest;

import java.util.List;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class LlamadaApi {

	private final DireccionesClient client;
	
	public LlamadaApi(DireccionesClient client) {
		this.client = client;
	}
	
	@EventListener(ApplicationReadyEvent.class)
	public void appReady() {
		try {
			// List<DireccionDTOPeticion> direcciones = client.listarDirecciones();
			var direcciones = client.listarDirecciones();
			System.out.println("Direcciones recibidas: " + direcciones);
		}catch(Exception e) {
			System.err.println("Error llamando a la API: " + e.getMessage());
		}
		
	}
	
}
