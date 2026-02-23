
package com.banking.cblos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
 
import com.banking.cblos.model.User;
import com.banking.cblos.service.UserService;
@RequestMapping("/api")
@Controller
public class UserController {
	
	@Autowired
	UserService service;
	@GetMapping("/user/{id}")
	@ResponseBody
	public User getController(@PathVariable int id) {
		return service.getService(id);
	}
 
}