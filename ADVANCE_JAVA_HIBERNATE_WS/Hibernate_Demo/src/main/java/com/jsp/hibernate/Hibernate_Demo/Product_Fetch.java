package com.jsp.hibernate.Hibernate_Demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Product_Fetch {
	public static void main(String[] args) {
		Configuration cfg=new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Product.class);
		SessionFactory sf=cfg.buildSessionFactory();
		Session session =sf.openSession();
		Transaction tarn=session.beginTransaction();
		
		//get()
		Product p=session.get(Product.class,101);
	     System.out.println(p);
	     
		
		tarn.commit();
		session.close();
		sf.close();
	}

}
