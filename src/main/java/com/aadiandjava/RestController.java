package com.aadiandjava;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@org.springframework.web.bind.annotation.RestController
public class RestController {

	@GetMapping("/user/{id}")
	public User getUser(@PathVariable int id)
	{
		User user=new User(1, "Ram","Pune");
		
		return user;
	}
}
