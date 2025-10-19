package com.jsp.hibernate.action_movie_dao;

import java.util.ArrayList;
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
import javax.transaction.Transaction;

import com.jsp.hibernate.action_movie_entity.Actor;
import com.jsp.hibernate.action_movie_entity.Movie;

public class MovieDao {
	Scanner sc = new Scanner(System.in);
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql-config");

	public void addMovie() {
		Movie movie = new Movie();
		System.out.println("enter the movie Id");
		movie.setMovieId(sc.nextInt());

		System.out.println("Enter the movie Name");
		movie.setMovieName(sc.next());

		System.out.println("Enter the movie Director");
		movie.setDirection(sc.next());

		System.out.println("enter the movie genre");
		movie.setGenre(sc.next());

		System.out.println("enter the movie verdit");
		movie.setVerdict(sc.next());

		System.out.println("enter the movie Collection");
		movie.setCollection(sc.nextInt());

		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();

		System.out.println();
		System.out.println("all actor details");
		System.out.println();
		Query query = em.createQuery("From Actor");
		List<Actor> actors = query.getResultList();
		for (Actor actor : actors) {
			System.out.println(actor);
		}
		System.out.println();
		System.out.println("Choose the Actor ids to be added to the Movie");

		List<Actor> actorsList = new ArrayList<Actor>();

		String ids = sc.next();
		for (String id : ids.split(",")) {
			int actorId = Integer.parseInt(id);
			Actor actor = em.find(Actor.class, actorId);
			actorsList.add(actor);
		}

		movie.setActions(actorsList);
		em.persist(movie);

		et.commit();
		em.close();
	}

	public void findMovieByName() {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();

		Query query = em.createQuery("select a from Movie a where movieName=?1");
		System.out.println("Enter the movie name");
		query.setParameter(1, sc.next());
		List<Movie> movie = query.getResultList();
		System.out.println(movie);
	}

	public void findAllMoviesByGenne() {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();

		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<Movie> cq = cb.createQuery(Movie.class);
		Root<Movie> root = cq.from(Movie.class);
		cq.select(root);
		System.out.println("Enter the genne");
		cq.where(cb.equal(root.get("genre"), sc.next()));
		Query query = em.createQuery(cq);
		List<Movie> result = query.getResultList();
		System.out.println(result);

	}

	public void findAllMovieByDirector() {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();

		Query query = em.createQuery("Select m from Movie m where direction=?1");
		System.out.println("Enter the director name");
		query.setParameter(1, sc.next());
		List<Movie> movie = query.getResultList();
		System.out.println(movie);
	}

	public void findAllMoviesWithCollectionGreaterThen() {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();

		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<Movie> cq = cb.createQuery(Movie.class);
		Root<Movie> root = cq.from(Movie.class);
		cq.select(root);
		System.out.println("Enter the collection");
		cq.where(cb.gt(root.get("collection"), sc.nextInt()));
		Query query = em.createQuery(cq);
		List<Movie> result = query.getResultList();
		for (Movie results : result) {
			System.out.println(results);
		}

	}

	public void updateMovieCollectionByVerdict() {

		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();

		Query query = em.createQuery("update Movie m set collection=m.collection+?1 where m.verdict=?2");
		System.out.println("Enter the collection");
		query.setParameter(1, sc.nextInt());
		System.out.println("Enter the verdict");
		query.setParameter(2, sc.next());
		int result = query.executeUpdate();
		if (result != 0)
			System.out.println("Data updated");
		else
			System.out.println("Data not updated");

		et.commit();
		em.close();

	}

	public void AllMoviesByActorId() {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();

		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<Movie> cq = cb.createQuery(Movie.class);
		Root<Movie> root1=cq.from(Movie.class);
		Root<Actor> root2 = cq.from(Actor.class);
		cq.multiselect(root1,root2);
		System.out.println("Enter the actor id");
		cq.where(cb.equal(root2.get("actorId"),sc.nextInt()));
		Query query = em.createQuery(cq);
		List<Movie> result = query.getResultList();
		for (Movie results : result) {
			System.out.println(results);
		}

	}
}
