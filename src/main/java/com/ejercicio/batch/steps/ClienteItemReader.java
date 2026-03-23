package com.ejercicio.batch.steps;

import java.nio.charset.StandardCharsets;

import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.LineMapper;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.infrastructure.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.infrastructure.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.infrastructure.item.file.transform.DelimitedLineTokenizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

import com.ejercicio.domain.entity.Cliente;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Configuration
public class ClienteItemReader {

	@Bean
	public FlatFileItemReader<Cliente> ClienteReader(){
		
		log.info("leyendo");
		
		return new FlatFileItemReaderBuilder<Cliente>()
				.name("readClientes")
				.resource(new ClassPathResource("clientes.csv"))
				.linesToSkip(1)
				.encoding(StandardCharsets.UTF_8.name())
				.lineMapper(getLineMapper())
				.build();
	}
	
	
	public LineMapper<Cliente> getLineMapper(){
		DefaultLineMapper<Cliente> lineMapper = new DefaultLineMapper<>();
		DelimitedLineTokenizer lineTokenizer = new DelimitedLineTokenizer();
		
		String[] columns = new String[] {"id", "dni", "nombre", "email"};
		int[] indexFields = new int[] {0, 1, 2, 3};
		
		lineTokenizer.setNames(columns);
		lineTokenizer.setIncludedFields(indexFields);
		lineTokenizer.setDelimiter(",");
		
		BeanWrapperFieldSetMapper<Cliente> fieldSetMapper = new BeanWrapperFieldSetMapper<>();
		fieldSetMapper.setTargetType(Cliente.class);
		
		lineMapper.setLineTokenizer(lineTokenizer);
		lineMapper.setFieldSetMapper(fieldSetMapper);
		
		return lineMapper;
		
	}
	
}
