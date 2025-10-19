package com.jsp.hibernate.HIbernate_Demo1;

import java.awt.datatransfer.Transferable;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.jsp.hibernate.Hibernate_Demo.Product;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
 
    	
        Configuration cfg=new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Product_Fetch.class);
        SessionFactory sf=cfg.buildSessionFactory();
        Session s=sf.openSession();
        
        Transaction t=s.beginTransaction();
        
        //get()
        Product product= s.get(Item.class,101);
        System.out.println(product);
        
        t.commit();
        s.close();
        sf.close();
        
    }
}
