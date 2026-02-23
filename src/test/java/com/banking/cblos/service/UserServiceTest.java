package com.banking.cblos.service;

import org.junit.jupiter.api.Test;

import com.banking.cblos.repo.UserRepoImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.assertj.core.api.Assertions.fail;
import static org.mockito.Mockito.when;
 

import org.mockito.Mockito;
 
import com.banking.cblos.model.User;


 
public class UserServiceTest {
	
	@Test
	void UserServiceTest() {
		UserRepoImpl repo = Mockito.mock(UserRepoImpl.class);
		when(repo.findById(100)).thenReturn(new User(100,"sam","Hyd"));
		UserService service = new UserService(repo);
		User u=service.getService(100);
		assertEquals("sam",u.getName());
	}
	
	@Test
	void testGetService() {
		fail("Not yet implimented");
	}
 
}
