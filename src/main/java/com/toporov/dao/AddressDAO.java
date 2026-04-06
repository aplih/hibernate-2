package com.toporov.dao;


import com.toporov.domain.Address;
import org.hibernate.SessionFactory;

public class AddressDAO extends GenericDAO<Address> {
    public AddressDAO(SessionFactory sessionFactory){
        super(Address.class, sessionFactory);
    }
}
