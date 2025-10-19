package com.jsp.hibernate.queries_criteria_builder;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaDelete;
import javax.persistence.criteria.CriteriaUpdate;
import javax.persistence.criteria.Root;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.jsp.hibernate.queries.hql.Product;

public class Criteria_Query_Delete_App {
	public static void main(String[] args) {
		Configuration cfg = new Configuration().configure().addAnnotatedClass(Product.class);
		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();
		Transaction trans = session.beginTransaction();
		
		CriteriaBuilder cb=session.getCriteriaBuilder();
		CriteriaDelete<Product> cu=cb.createCriteriaDelete(Product.class);
		Root<Product> root=cu.from(Product.class);
		cu.where(cb.equal(root.get("productId"),102));
		
		Query<Product> query=session.createQuery(cu);
		int results=query.executeUpdate();
		System.out.println(results);
		
		trans.commit();
		session.close();
		sf.close();

	}
	

}
