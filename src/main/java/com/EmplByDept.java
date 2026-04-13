package com;

import java.util.List;
import java.util.Scanner;

import com.entity.Employee;
import com.service.EmployeeService;

public class EmplByDept {

	public static void main(String[] args) {
		EmployeeService service = new EmployeeService();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Department....");
		String dept = sc.next();
		List<Employee> emp = service.getEmployeeByDept(dept);	
		
		System.out.println(emp);

	}

}
