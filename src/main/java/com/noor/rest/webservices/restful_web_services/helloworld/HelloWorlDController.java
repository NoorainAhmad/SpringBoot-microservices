package com.noor.rest.webservices.restful_web_services.helloworld;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMethod;
//REST API

@RestController
public class HelloWorlDController {

	// hello world
	
//	@RequestMapping(method = RequestMethod.GET , path= "/hello-world")
   @GetMapping(path= "/hello-world")
	public String helloWorld() {
		
		return "Helloworld";
	}
   @GetMapping(path= "/hello-world-Bean")
   
   public HelloWorldBean helloWorldbean() {
	    return new HelloWorldBean("HelloWorld");
   }
   
   // path Parameter
   //user/{id}/todos{id}/ => //user2/{id}/todos2{id}/ 
   //hello-world-path-variable-name
   
   @GetMapping(path= "/hello-world/path-variable/{name}")
   public HelloWorldBean helloWorldPathVariable( String name) {
	    return new HelloWorldBean(String.format("Hello world, %s" ,name));
  }
   
   
   
}
