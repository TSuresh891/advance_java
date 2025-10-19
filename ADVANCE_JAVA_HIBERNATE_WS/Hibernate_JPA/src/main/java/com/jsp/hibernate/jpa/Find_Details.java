package com.jsp.hibernate.jpa;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class Find_Details {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("mysql-config");
	       EntityManager em=emf.createEntityManager();
	       EntityTransaction et=em.getTransaction();
	       et.begin();
	       
	      
	}

}
