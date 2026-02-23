package com.smart.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.smart.dao.UserRepository;
import com.smart.entities.User;

public class MyUserDetailsService implements UserDetailsService {
	
	@Autowired
	UserRepository repository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		System.out.println("The email is: " + username);
		
		User byUsername = repository.findByEmail(username);
		
		

		
		if (byUsername == null) {
			System.out.println("User not found: " + byUsername);
			throw new UsernameNotFoundException(username);
		}
		
		System.out.println("User found: " + byUsername);
		
		return new CustomUserDetails(byUsername);
	}

}
