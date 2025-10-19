package com.jsp.hibernate.Hibernate_JSP_Action_MovieDB;

import com.jsp.hibernate.action_movie_dao.ActionDao;
import com.jsp.hibernate.action_movie_dao.MovieDao;

public class App 
{
    public static void main( String[] args )
    {
        //ActionDao ac=new ActionDao();
//        ac.addActor();
        //ac.findActorIdById();
        //ac.findActorByName();
        //ac.findAllActorsByIndestry();
        //ac.findAllActorsBetweenAge();
        //ac.updateActorNationality();
        //ac.deleteAllActorsById();
        
        MovieDao m=new MovieDao();
        //m.addMovie();
        //m.findMovieByName();
        //m.findAllMoviesByGenne();
        //m.findAllMovieByDirector();
       // m.findAllMoviesWithCollectionGreaterThen();
        //m.updateMovieCollectionByVerdict();
        m.AllMoviesByActorId();
    }
}
