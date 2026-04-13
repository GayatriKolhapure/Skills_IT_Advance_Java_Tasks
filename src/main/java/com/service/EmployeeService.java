package com.service;

import java.util.List;

import com.entity.Employee;
import com.repo.EmployeeRepo;

public class EmployeeService {
	
	 private EmployeeRepo repo = new EmployeeRepo();

	 public List<Employee> getEmployeeBySalary(double salary) {
		return repo.getEmployeeBySalary(salary);
	 }

	 public List<Object[]> getEmpNameAndSalary() {
		return repo.getEmpNameAndSalary();
	 }

	 public List<Employee> getEmployeeByDept(String dept) {
		return repo.getEmployeeByDept(dept);
	 }


	 public List<Employee> getEmployeeSortedBySalary() {
		return repo.getEmployeeSortedBySalary();
	 }
	 
	

}
