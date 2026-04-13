package com;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.config.HibernateConfig;
import com.entity.Employee;
import com.service.EmployeeService;

public class GetEmployeeBySalary {

	public static void main(String[] args) {
		EmployeeService service = new EmployeeService();
		
		Session session = HibernateConfig.getSessionFactory().openSession();
		
		Transaction tr = session.beginTransaction(); 
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Salary....");
		double salary = sc.nextDouble();
		List<Employee> emp = service.getEmployeeBySalary(salary);	
		
		System.out.println(emp);

	}

}
