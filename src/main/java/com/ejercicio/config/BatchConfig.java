package com.ejercicio.config;

import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.EnableJdbcJobRepository;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.job.parameters.RunIdIncrementer;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.batch.core.launch.support.JobOperatorFactoryBean;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.transaction.PlatformTransactionManager;

import com.ejercicio.batch.consumingRest.DireccionesClient;
import com.ejercicio.batch.dto.ClienteDTOCompleto;
import com.ejercicio.batch.steps.ClienteItemProcessor;
import com.ejercicio.batch.steps.ClienteItemWriter;
import com.ejercicio.domain.entity.Cliente;


@Configuration
// @EnableBatchProcessing
@EnableJdbcJobRepository
public class BatchConfig{
	
	@Bean ClienteItemWriter itemWriter() {
		return new ClienteItemWriter();
	}
	
	@Bean ClienteItemProcessor itemProcessor(DireccionesClient direcciones) {
		return new ClienteItemProcessor(direcciones);
	}
	
	@Bean
	public TaskExecutor taskExecutor() {
		ThreadPoolTaskExecutor taskExecutor = new ThreadPoolTaskExecutor();
		taskExecutor.setCorePoolSize(1);
		taskExecutor.setMaxPoolSize(5);
		taskExecutor.setQueueCapacity(5);
		taskExecutor.initialize();
		return taskExecutor;
	}
	
	@Bean
	public Step readFile(JobRepository jobRepository,
			PlatformTransactionManager transactionManager,
			ItemReader<Cliente> itemReader,
			ClienteItemWriter itemWriter,
			ClienteItemProcessor itemProcessor) {
		
		return new StepBuilder("completarDirecciones", jobRepository)
				.<Cliente, ClienteDTOCompleto>chunk(10).transactionManager(transactionManager)
				.reader(itemReader)
				.processor(itemProcessor)
				.writer(itemWriter)
				.listener(itemProcessor)
				.build();
	}
	
	@Bean
	public Job job(JobRepository jobRepository, Step readFile) {
		
		return new JobBuilder("completarDirecciones", jobRepository)
				.incrementer(new RunIdIncrementer())
				.start(readFile)
				.build();
		
	}
	
	@Bean(name = "customJobOperator")
	public JobOperatorFactoryBean customJobOperator(JobRepository jobRepository, TaskExecutor taskExecutor) throws Exception{
		JobOperatorFactoryBean factory = new JobOperatorFactoryBean();
		factory.setJobRepository(jobRepository);
		factory.setTaskExecutor(taskExecutor);
		return factory;		
	}

}
