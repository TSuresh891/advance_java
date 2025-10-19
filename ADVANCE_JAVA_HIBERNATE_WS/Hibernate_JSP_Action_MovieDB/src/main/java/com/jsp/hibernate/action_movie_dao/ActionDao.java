package com.jsp.hibernate.action_movie_dao;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import com.jsp.hibernate.action_movie_entity.Actor;

public class ActionDao {
	Scanner sc = new Scanner(System.in);
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql-config");

	public void addActor() {
		Actor actor = new Actor();
		System.out.println("Enter the details of the actor");
		actor.setActorId(sc.nextInt());
		actor.setActorName(sc.next());
		actor.setAge(sc.nextInt());
		actor.setIndustry(sc.next());
		actor.setNationality(sc.next());
		actor.setSalary(sc.nextInt());

		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();

		em.persist(actor);

		et.commit();
		em.close();

	}

	public void findActorIdById() {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();

		Actor actor = em.find(Actor.class, sc.nextInt());
		System.out.println(actor);
	}

	public void findActorByName() {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();

		Query query = em.createQuery("select a from Actor a where actorName=?1");
		System.out.println("Enter Name:-");
		query.setParameter(1, sc.next());
		List<Actor> result=query.getResultList();
		System.out.println(result);

	}
	
	public void findAllActorsByIndestry() {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		
		CriteriaBuilder cb=em.getCriteriaBuilder();
		CriteriaQuery<Actor> cq=cb.createQuery(Actor.class);
		Root<Actor> root=cq.from(Actor.class);
		cq.select(root);
		System.out.println("Enter the inductry name");
		cq.where(cb.equal(root.get("industry"),sc.next()));
		Query query=em.createQuery(cq);
		List<Actor> result=query.getResultList();
		System.out.println(result);
		
	}
	
	public void findAllActorsBetweenAge() {
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		
		CriteriaBuilder cb=em.getCriteriaBuilder();
		CriteriaQuery<Actor> cq=cb.createQuery(Actor.class);
		Root<Actor> root=cq.from(Actor.class);
		cq.select(root);
		System.out.println("Enter the age between ");
		cq.where(cb.between(root.get("age"),sc.nextInt(),sc.nextInt()));
		Query query=em.createQuery(cq);
		List<Actor> result=query.getResultList();
		for(Actor results:result) {
			System.out.println(results);
		}
		
	}
	public void updateActorNationality() {
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		
		Query query=em.createQuery("update Actor a set a.nationality=?1 where a.actorId=:id");
		System.out.println("Enter the nationality to update");
		query.setParameter(1,sc.next());
		System.out.println("enter the id for update");
		query.setParameter("id",sc.nextInt());
		
		int row=query.executeUpdate();
		if(row!=0) {
			System.out.println("Data updated");
		}
		else
			System.out.println("Data not updated");
		
		et.commit();
		em.close();
	}
	public void deleteAllActorsById() {
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		
		Query query=em.createQuery("delete from Actor a where a.industry=?1");
		System.out.println("Enter the inductry to delete");
		query.setParameter(1,sc.next());
		
		int row=query.executeUpdate();
		
		if(row!=0) {
			System.out.println("Data is deleted");
		}
		else
			System.out.println("Data not deleted");
		
		et.commit();
		em.close();
	}

}
