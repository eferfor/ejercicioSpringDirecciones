package com.ejercicio.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;

@Configuration
public class OpenAPIConfig {

	@Bean
	public OpenAPI defineOpenAPI() {
		Server server = new Server();
		server.setUrl("http://localhost/8080/api/");
		server.setDescription("API de direcciones de clientes");
		
		Contact contact = new Contact();
		contact.setName("Elena Formoso");
		contact.setEmail("ejemplo@ejemplo.com");
		
		Info information = new Info()
				.title("Direcciones")
				.version("1.0")
				.description("Api de direcciones de clientes")
				.contact(contact);
		
		return new OpenAPI().info(information).servers(List.of(server));
	}
	
}
