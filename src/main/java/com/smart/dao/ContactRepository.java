package com.smart.dao;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.smart.entities.Contact;
import com.smart.entities.User;

public interface ContactRepository extends CrudRepository<Contact, Integer>{
	List<Contact> findByUser(User user);
	int countByUser(User user);
}
