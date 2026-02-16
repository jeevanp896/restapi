package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.login;
import com.example.demo.service.loginservice;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:4200")
public class logincontroller {
	@Autowired
	loginservice service;
	@PostMapping("/login")
	public String add(@RequestBody login l)
	{
		return service.add(l);
	}
	//adding single user
	@GetMapping("/logindatas")
	public List<login> getall()
	{
		return service.getall();
	}//getting multiple users
	@DeleteMapping("/login/{email}")
	public String delete(@PathVariable String email){
		return service.delete(email);
	}//deleting a user
	@GetMapping("/logindata/{email}")
	public login getbyemail(@PathVariable String email)
	{
		return service.getbyemail(email);
	}//getting single user
	@PutMapping("/loginupdate/{email}")
	public String update(@RequestBody login l,@PathVariable String email)
	{
		return service.update(l, email);
	}//updating 
	@PostMapping("/logins")
	public List<login> adddatas(@RequestBody List<login> l){
		return service.adddatas(l);
	}
	
	
}

