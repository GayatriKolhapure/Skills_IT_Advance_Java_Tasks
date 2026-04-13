package com;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.config.HibernateConfig;
import com.entity.Employee;
import com.service.EmployeeService;

public class AddEmployee {
	
	
	EmployeeService service = new EmployeeService();
	
	public static void main(String[] args) {
		 
	
			Session session = HibernateConfig.getSessionFactory().openSession();
			
			Transaction tr = session.beginTransaction(); // start database transaction
			
			Employee e1 = new Employee("Aarvi", "IT", 50000);
			session.persist(e1);

			Employee e2 = new Employee("Vihaan", "HR", 42000);
			session.persist(e2);

			Employee e3 = new Employee("Aadhya", "Finance", 55000);
			session.persist(e3);

			Employee e4 = new Employee("Kabir", "IT", 67000);
			session.persist(e4);

			Employee e5 = new Employee("Anaya", "HR", 48000);
			session.persist(e5);

			Employee e6 = new Employee("Arjun", "Finance", 60000);
			session.persist(e6);

			Employee e7 = new Employee("Ishaan", "IT", 72000);
			session.persist(e7);

			Employee e8 = new Employee("Diya", "HR", 39000);
			session.persist(e8);

			Employee e9 = new Employee("Riya", "Finance", 53000);
			session.persist(e9);

			Employee e10 = new Employee("Krishna", "IT", 75000);
			session.persist(e10);

			Employee e11 = new Employee("Meera", "HR", 46000);
			session.persist(e11);

			Employee e12 = new Employee("Dev", "Finance", 58000);
			session.persist(e12);

			Employee e13 = new Employee("Saanvi", "IT", 64000);
			session.persist(e13);

			Employee e14 = new Employee("Aditya", "HR", 43000);
			session.persist(e14);

			Employee e15 = new Employee("Myra", "Finance", 61000);
			session.persist(e15);

			Employee e16 = new Employee("Aryan", "IT", 70000);
			session.persist(e16);

			Employee e17 = new Employee("Sara", "HR", 47000);
			session.persist(e17);

			Employee e18 = new Employee("Rudra", "Finance", 56000);
			session.persist(e18);

			Employee e19 = new Employee("Kiara", "IT", 68000);
			session.persist(e19);

			Employee e20 = new Employee("Om", "HR", 41000);
			session.persist(e20);
			tr.commit();
			
			

	}

}
