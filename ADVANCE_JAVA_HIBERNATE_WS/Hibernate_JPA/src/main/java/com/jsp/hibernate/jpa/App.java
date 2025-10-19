package com.jsp.hibernate.jpa;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class App 
{
    public static void main( String[] args )
    {
//    	Player player=new Player();
//    	player.setAge(101);
//    	player.setPlayerName("Dhoni");
//    	player.setAge(45);
    	
       EntityManagerFactory emf=Persistence.createEntityManagerFactory("mysql-config");
       EntityManager em=emf.createEntityManager();
       EntityTransaction et=em.getTransaction();
       et.begin();
       
       //em.persist(player);
      Player p=em.find(Player.class,0);
      System.out.println(p);
       et.commit();
       em.close();
       emf.close();
    }
}
