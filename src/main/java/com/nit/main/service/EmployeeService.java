package com.nit.main.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.main.entity.Employee;
import com.nit.main.repository.EmployeRepository;

@Service
public class EmployeeService {

	@Autowired
	EmployeRepository repository;

	public void saveEmployee(Employee emp) {

		Employee save = repository.save(emp);
		System.out.println(save);
		System.out.println("Emloyee Data is inserted Successfully");

	}

	public void getAll() {
		repository.findAll().forEach(System.out::println);
	}

	public void getDepartment(String dept) {
		repository.findByDepartment(dept).forEach(s -> System.out.println(s));

	}

	public void getBySalaryGreterThan(Double salary) {
		repository.findBySalaryGreaterThan(salary).forEach(s -> System.out.println(s));
	}

	public void updateSalary(Long id, Double salary) {

		int updateSalaryById = repository.updateSalaryById(id, salary);
		if (updateSalaryById == 0)
			System.out.println("record is not deleted");
		else
			System.out.println("Salary is update Successfully");
	}

	public void deleteByName(String name) {
		int res = repository.deleteByName(name);
		if (res == 0) {
			System.out.println("Student Record is not deleted Successfully");
		} else
			System.out.println("Student Record is deleted Successfully");

	}

}
