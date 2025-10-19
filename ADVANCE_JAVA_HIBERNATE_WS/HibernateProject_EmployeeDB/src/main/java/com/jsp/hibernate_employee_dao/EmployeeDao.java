package com.jsp.hibernate_employee_dao;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.jsp.hibernate_employee_entity.Employee;

public class EmployeeDao {
	

	Configuration cfg = new Configuration().configure().addAnnotatedClass(Employee.class);
	SessionFactory sf = cfg.buildSessionFactory();
	Scanner sc=new Scanner(System.in);
	

	public void addEmployee() {
		
		Session session = sf.openSession();
		Transaction trans=session.beginTransaction();
		
		Employee emp=new Employee();
		emp.setEmployeeId(sc.nextInt());
		emp.setEmployeeName(sc.next());
		emp.setEmail(sc.next());
		emp.setDesignation(sc.next());
		emp.setSalary(sc.nextInt());
		session.save(emp);
		
		trans.commit();
		
	}
	
	public void findEmployeeById() {
		Session session=sf.openSession();
		Transaction trans=session.beginTransaction();
		
		Employee emp=session.get(Employee.class,sc.nextInt());
		System.out.println(emp);
	}
	
	public void updateEmployeeDescAndSalaryById() {
		Session session=sf.openSession();
		Transaction trans=session.beginTransaction();
		
		System.out.println("Enter the id");
		Employee emp= session.get(Employee.class,sc.nextInt());
		System.out.println("Enter the Salary");
		emp.setSalary(sc.nextInt());
		session.update(emp);
		trans.commit();
	}
	
	public void deleteEmployeeId() {
		Session session=sf.openSession();
		Transaction trans=session.beginTransaction();
		
		System.out.println("Enter the id");
		Employee emp= session.get(Employee.class,sc.nextInt());
		session.delete(emp);
		
		trans.commit();
	}

}
