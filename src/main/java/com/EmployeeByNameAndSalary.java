package com;

import java.util.Arrays;
import java.util.List;

import com.service.EmployeeService;

public class EmployeeByNameAndSalary {

	public static void main(String[] args) {
		EmployeeService service = new EmployeeService();
		
		
		List<Object[]> list = service.getEmpNameAndSalary();
		
		System.out.println("Name \t Salary");
		for (Object[] row : list) {
			System.out.println(row[0]+"\t"+ row[1]);
		 }
		 
//		 System.out.println(list);
	}

}
