package com.ejercicio;

import java.util.Date;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EjercicioSpringBatchApplication {
	
	@Autowired
	private JobOperator jobOperator;
	
	@Autowired
	private Job job;

	public static void main(String[] args) {
		SpringApplication.run(EjercicioSpringBatchApplication.class, args);
	}

	
	// Esto hace que no funcione la API????
	/*
	@Bean
	CommandLineRunner init() {
		return args -> {
			JobParameters jobParameters = new JobParametersBuilder()
					.addString("name", "chunk")
					.addLong("id", System.currentTimeMillis())
					.addDate("date", new Date())
					.toJobParameters();
			
			jobOperator.start(job, jobParameters);
		};
	}*/
	
}
