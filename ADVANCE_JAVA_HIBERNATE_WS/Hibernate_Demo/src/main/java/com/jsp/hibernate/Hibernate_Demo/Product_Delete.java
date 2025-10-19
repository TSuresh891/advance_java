package com.jsp.hibernate.Hibernate_Demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Product_Delete {
	public static void main(String[] args) {
		Configuration cfg=new Configuration().configure().addAnnotatedClass(Product.class);
		
		SessionFactory sf=cfg.buildSessionFactory();
	    Session session=sf.openSession();
	    Transaction tran=session.beginTransaction();
	    
	    //fetching the data from the database
	    Product product=session.get(Product.class,100);
	    
	    //Deletion  the data from the database
	    session.delete(product);
	    
	    tran.commit();
	    session.close();
	    sf.close();
	}

}
