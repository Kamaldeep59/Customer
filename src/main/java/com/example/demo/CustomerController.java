 package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerController {
	
	@PostMapping("")
	String addCustomer(@RequestBody Customer c) {
		if(c.getAge() < 18) {
			
			return "he is not eligible";
		}
		return "customer is added" ;
	}
	
	@GetMapping("viewCustomer")
	Customer viewCustomer(){
		
		Customer dc = new Customer();
		dc.setAddress("uk");
		dc.setAge(22);
		dc.setEmail("kamal@gmail.com");
		dc.setName("kamal");
	
		
		return dc;	
	}

}

