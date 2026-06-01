package com.nit.main.runner;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.main.entity.Employee;
import com.nit.main.service.EmployeeService;

@Component
public class EmployeeRunner implements CommandLineRunner {

	@Autowired
	EmployeeService service;

	@Override
	public void run(String... args) throws Exception {

		service.saveEmployee(new Employee("vivek", "support", 30000D, LocalDate.of(2026, 4, 15)));

		service.getAll();

		service.getDepartment("support");

		service.getBySalaryGreterThan(25000D);

		service.updateSalary(1L, 25000D);
		
		service.deleteByName("vivek");
	}

}
