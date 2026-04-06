package com.toporov.dao;

import com.toporov.domain.Customer;
import org.hibernate.SessionFactory;

public class CustomerDAO extends GenericDAO<Customer>{
    public CustomerDAO(SessionFactory sessionFactory){
        super(Customer.class, sessionFactory);
    }
}
