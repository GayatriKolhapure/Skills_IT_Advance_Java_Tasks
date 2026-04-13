package com.config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.entity.Employee;


public class HibernateConfig {
	public static SessionFactory getSessionFactory() {
		SessionFactory sf = null;
		
		if(sf == null) {
			try {
				Configuration cfg = new Configuration(); //DB connection details Hibernate properties Mapping info (entities)
				cfg.configure(); //loads hibernate.cfg.xml file
				cfg.addAnnotatedClass(Employee.class);// this class (Student) as an entity and map it to a database table
				 
				sf = cfg.buildSessionFactory();//buildSessionFactory() creates a SessionFactory object using Hibernate configuration, which is used to open sessions for database interaction
						
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		return sf;
	}

}
