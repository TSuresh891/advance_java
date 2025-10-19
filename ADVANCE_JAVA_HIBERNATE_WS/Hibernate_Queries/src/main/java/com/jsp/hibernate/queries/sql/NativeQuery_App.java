package com.jsp.hibernate.queries.sql;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.NativeQuery;

import com.jsp.hibernate.queries.hql.Product;

public class NativeQuery_App {
	public static void main(String[] args) {
		Configuration cfg = new Configuration().configure().addAnnotatedClass(Product.class);
		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();
		Transaction trans = session.beginTransaction();
		
//		//Fetching Operation
//		NativeQuery<Product> nativeQuery=session.createNativeQuery("SELECT *FROM PRODUCT",Product.class);
//		List<Product> product=nativeQuery.list();
//		for(Product products:product) {
//			System.out.println(products);
//		}
		
		//Update Query
//		NativeQuery<Product> nativeQuery=session.createNativeQuery("Update Product set productName=:name where productId=:id",Product.class);
//		nativeQuery.setParameter("name","Car");
//		nativeQuery.setParameter("id",101);
//
//		int rowUpdated=nativeQuery.executeUpdate();
//		if(rowUpdated>0) {
//			System.out.println("Data Updated");
//		}
//		else
//			System.out.println("Data not updated");
		
		trans.commit();
		session.close();
		sf.close();

	}
}
