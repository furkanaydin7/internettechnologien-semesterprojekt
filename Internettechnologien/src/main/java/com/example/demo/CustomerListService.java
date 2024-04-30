package com.example.demo;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerListService {
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@GetMapping(path = "/api/customers", produces = "application/json")
	public List<Customer> getCustomer(@RequestParam(required = false) String filter) {
		return customerRepository.getCustomers();
	}

}
