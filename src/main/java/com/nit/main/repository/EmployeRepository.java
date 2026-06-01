package com.nit.main.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.nit.main.entity.Employee;

import jakarta.transaction.Transactional;

@Repository
public interface EmployeRepository extends JpaRepository<Employee, Long> {
	
	List<Employee> findByDepartment(String department);
	
	List<Employee> findBySalaryGreaterThan(Double salary);
	
	@Modifying
	@Transactional
	@Query("update Employee e set e.salary = :salary where e.id = :id")
	int  updateSalaryById(Long id, Double salary);
	
	@Modifying
	@Transactional
	@Query("delete from Employee e where e.name = :name")
	int deleteByName(@Param("name") String name);

}
