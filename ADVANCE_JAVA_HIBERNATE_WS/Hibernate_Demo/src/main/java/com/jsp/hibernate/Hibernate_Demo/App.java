package com.jsp.hibernate.Hibernate_Demo;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Product product=new Product();
    	product.setProductId(102);
    	product.setProductName("watch");
    	product.setProductPrice(200);
    	
    	Configuration cfg=new Configuration();
    	cfg.configure();
    	cfg.addAnnotatedClass(Product.class);
    	SessionFactory sf=cfg.buildSessionFactory();
    	Session session =sf.openSession();
    	Transaction tarn=session.beginTransaction();
    	
    	session.save(product);
    	tarn.commit();
    	session.close();
    	sf.close();
    }
    
}
