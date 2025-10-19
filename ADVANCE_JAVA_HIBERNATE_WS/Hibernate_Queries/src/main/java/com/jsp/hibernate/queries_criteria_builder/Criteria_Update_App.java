package com.jsp.hibernate.queries_criteria_builder;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaUpdate;
import javax.persistence.criteria.Root;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.jsp.hibernate.queries.hql.Product;

public class Criteria_Update_App {
	public static void main(String[] args) {
		Configuration cfg = new Configuration().configure().addAnnotatedClass(Product.class);
		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();
		Transaction trans = session.beginTransaction();
		
		//Update Operation
		CriteriaBuilder cb=session.getCriteriaBuilder();
		CriteriaUpdate<Product> cu=cb.createCriteriaUpdate(Product.class);
		Root<Product> root=cu.from(Product.class);
		cu.set(root.get("productId"),101);
		cu.where(cb.equal(root.get("productPrice"),40000));
		
		
		//executing the query constructed by CriteriaQuery
		Query<Product> query=session.createQuery(cu);
		int results=query.executeUpdate();
		System.out.println(results);
		
		trans.commit();
		session.close();
		sf.close();
	}

}
