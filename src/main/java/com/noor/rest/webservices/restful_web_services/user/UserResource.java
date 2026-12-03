package com.noor.rest.webservices.restful_web_services.user;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class UserResource {
 
	private UserDaoService service;
	
	public UserResource(UserDaoService service) {
		super();
		this.service = service;
	}
	//Get Users
	@GetMapping(value="/users")
	 public List<User> retrieveAllUsers(){
		 return service.findAll();
	 }
	
	@GetMapping(value="/users/{id}")
	public User retrieveUser(@PathVariable int id) {
		User user= service.findOne(id);
		if(user==null) {
			throw new UserNotFoundException("id:"+ id);			
		}
		return user;
	}
	 
	@PostMapping("/users")
	public ResponseEntity<User> createUser(@RequestBody User user) {
		service.save(user);
		return ResponseEntity.created(null).build();
	}
	
	
}
