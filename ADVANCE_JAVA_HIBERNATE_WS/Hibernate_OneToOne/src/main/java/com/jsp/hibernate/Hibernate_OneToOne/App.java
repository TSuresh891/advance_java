package com.jsp.hibernate.Hibernate_OneToOne;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {
		Person person = new Person();
		person.setPersonId(102);
		person.setPersonName("Suresh");

		Aadhar aadhar = new Aadhar();
		aadhar.setAadharId(2);
		aadhar.setAadharNo(1234567890122l);

		// Adding the Aadhar obj into Person
		  person.setAadhar(aadhar);
		// Adding the Person obj into Aadhar
		//aadhar.setPerson(person);

		Configuration cfg = new Configuration().configure().addAnnotatedClass(Person.class).addAnnotatedClass(Aadhar.class);
		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();
		Transaction trans = session.beginTransaction();

		session.save(person);
		session.save(aadhar);

		trans.commit();
		session.close();
		sf.close();

	}
}
