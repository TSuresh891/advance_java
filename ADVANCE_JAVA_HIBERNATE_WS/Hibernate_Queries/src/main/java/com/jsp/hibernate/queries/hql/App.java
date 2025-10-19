package com.jsp.hibernate.queries.hql;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class App {
	public static void main(String[] args) {
		Configuration cfg = new Configuration().configure().addAnnotatedClass(Product.class);
		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();
		Transaction trans = session.beginTransaction();

//		Query<Product> query = session.createQuery("SELECT p from Product p");
//		List<Product> products = query.list();
//		for (Product product : products) {
//			System.out.println(product);
//		}

//		Query<String> query = session.createQuery("SELECT p.productName from Product p");
//		List<String> products = query.list();
//		for (String product : products) {
//			System.out.println(product);
//		}
		//taking place holders from user we can take the keys also instand of taking nums
		Query<Product> query = session.createQuery("update Product p set p.productPrice=?1 where p.productId=:id");
		query.setParameter(1,100);
		query.setParameter("id",101);
		int row=query.executeUpdate();
	     if(row>0) {
	    	 System.out.println("data updated");
	     }
	     else
	    	 System.out.println("data not updated");
	     
//	     Query<Product> query = session.createQuery("delete from Product p where p.productId=102");
//	     int row=query.executeUpdate();
//	     if(row>0) {
//	    	 System.out.println("data deleted");
//	     }
//	     else
//	    	 System.out.println("data not deleted");
//		
		trans.commit();
		session.close();
		sf.close();

	}
}
