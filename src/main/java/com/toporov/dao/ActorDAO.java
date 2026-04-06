package com.toporov.dao;

import com.toporov.domain.Actor;
import org.hibernate.SessionFactory;

public class ActorDAO extends GenericDAO<Actor> {
    public ActorDAO(SessionFactory sessionFactory){
        super(Actor.class, sessionFactory);
    }
}
