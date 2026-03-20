package com.ejercicio.batch.controller;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BatchController {

	private final JobOperator jobOperator;
	private final JobRepository jobRepository;
	private final Job readFileWithChunkJob;

	public BatchController(@Qualifier("customJobOperator") JobOperator jobOperator, JobRepository jobRepository, Job readFileWithChunkJob) {
		this.jobOperator = jobOperator;
		this.jobRepository = jobRepository;
		this.readFileWithChunkJob = readFileWithChunkJob;
	}
	
	
	@GetMapping("/launch")
	public String launch() throws Exception{
		JobExecution execution = jobOperator.startNextInstance(readFileWithChunkJob);
		return "Job lanzado. executionId=" + execution.getId() + ", status=" + execution.getStatus();
	}
	
	@GetMapping("/batch/{executionId}/summary")
	public String summary(@PathVariable long executionId) throws Exception{
		return jobRepository.getJobExecution(executionId).toString();
	}
	
}
