package com.banking.cblos.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.banking.cblos.model.User;
import com.banking.cblos.repo.UserRepoImpl;
 
@Service
public class UserService {
	@Autowired
	UserRepoImpl repo;
 
	public UserService(UserRepoImpl repo) {
		super();
		this.repo = repo;
	}
	public User getService(int id) {
		return repo.findById(id);
	}
 
}
