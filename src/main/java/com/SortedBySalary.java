package com;

import java.util.List;
import java.util.Scanner;

import com.entity.Employee;
import com.service.EmployeeService;

public class SortedBySalary {

	public static void main(String[] args) {
		EmployeeService service = new EmployeeService();
		
	
		List<Employee> emp = service.getEmployeeSortedBySalary();	
		
		System.out.println(emp);

	}

}
