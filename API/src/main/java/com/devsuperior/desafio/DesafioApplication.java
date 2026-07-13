package com.devsuperior.desafio;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.devsuperior.desafio.entities.Employee;
import com.devsuperior.desafio.services.SalaryService;

@SpringBootApplication
public class DesafioApplication implements CommandLineRunner {

	private SalaryService salaryService;

	

	public DesafioApplication(SalaryService salaryService) {
		this.salaryService = salaryService;
	}

	public static void main(String[] args) {
		SpringApplication.run(DesafioApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Employee employee = new Employee("Maria", 4000.0);
		System.out.println(salaryService.netSalary(employee));
	}

}