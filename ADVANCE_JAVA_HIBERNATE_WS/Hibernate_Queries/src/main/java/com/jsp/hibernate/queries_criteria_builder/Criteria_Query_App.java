package com.jsp.hibernate.queries_criteria_builder;

import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.jsp.hibernate.queries.hql.Product;

public class Criteria_Query_App {
	public static void main(String[] args) {
		Configuration cfg = new Configuration().configure().addAnnotatedClass(Product.class);
		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();
		Transaction trans = session.beginTransaction();
		
		//To Fetch Operation
		CriteriaBuilder cb=session.getCriteriaBuilder();
		CriteriaQuery<String> cq=cb.createQuery(String.class);
		Root<Product> root=cq.from(Product.class);
		cq.select(root.get("productName"));
		cq.where(cb.between(root.get("productId"),101, 102));
		//cq.where(cb.equal(root.get("productId"),101));
		//cq.where(cb.gt(root.get("productId"),101));
		//cq.where(cb.lt(root.get("productId"),103));
		//cq.where(cb.like(root.get("productName"),"bus"));
		
		
		Query<String> query=session.createQuery(cq); 
		List<String> products=query.list();
		for(String product:products) {
			System.out.println(product);
		}
		
		trans.commit();
		session.close();
		sf.close();
		
		
	}

}
