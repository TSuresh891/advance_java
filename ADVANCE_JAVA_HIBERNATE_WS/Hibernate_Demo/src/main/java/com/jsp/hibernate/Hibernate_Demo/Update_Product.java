package com.jsp.hibernate.Hibernate_Demo;



import org.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration; 

public class Update_Product {
	public static void main(String[] args) {
		Configuration cfg=new Configuration().configure().addAnnotatedClass(Product.class);
		
		SessionFactory sf=cfg.buildSessionFactory();
		Session session=sf.openSession();
		Transaction trans=session.beginTransaction();
		
		Product product=session.get(Product.class,101);
		product.setProductPrice(20000000);
		
		System.out.println(product);
		
	}

}
