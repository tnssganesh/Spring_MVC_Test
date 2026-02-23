package com.banking.cblos.repo;

import org.springframework.stereotype.Repository;

import com.banking.cblos.model.User;
 
@Repository
public class UserRepoImpl {
	
	
	public User findById(int id) {
		return new User(100,"sam","Hyd");
	}
 
}
 