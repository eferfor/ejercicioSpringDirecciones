package com.ejercicio.config;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class ApplicationConfig {

	@Bean
	public DataSource dataSource() {
		DriverManagerDataSource driverManager = new DriverManagerDataSource();
		driverManager.setDriverClassName("com.mysql.cj.jdbc.Driver");
		driverManager.setUrl("jdbc:mysql://localhost:3306/cliente_rest_ejercicio");
		driverManager.setUsername("root");
		driverManager.setPassword("1234");
		return driverManager;
	}
	
}
