package com.jsp.hibernate.queries.criteria;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Projection;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.jsp.hibernate.queries.hql.Product;

public class Criteria_App {
	public static void main(String[] args) {
		Configuration cfg = new Configuration().configure().addAnnotatedClass(Product.class);
		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();
		Transaction trans = session.beginTransaction();
		
		Criteria criteria=session.createCriteria(Product.class);
		
		/**
		 * Restrictions  is used for where clause
		 */
		
		//criteria.add(Restrictions.eq("productId", 101));//eq(means greater then)
		//criteria.add(Restrictions.gt("productId", 102));//gt(means greater then)
		//criteria.add(Restrictions.lt("productId", 104));//lt(means less then)
		//criteria.add(Restrictions.between("productId",101,104));
		//criteria.add(Restrictions.like("productName","laptop"));
		
		/**
		 * Projection is used for select clause
		 */
		criteria.add(Restrictions.between("productId",101,102));// where clause
		criteria.setProjection(Projections.property("productName"));//select clause
		
		/**
		 * (internally it writes query like this)
		 * select p.productId from Product p where p.productId between(101,104)
		 */
		
		List<String> products=criteria.list();
		for(String product:products) {
			System.out.println(product);
		}
		
		trans.commit();
		session.close();
		sf.close();

	}

}
