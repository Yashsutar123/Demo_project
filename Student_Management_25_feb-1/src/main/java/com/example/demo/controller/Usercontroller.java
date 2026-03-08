package com.example.demo.controller;

import java.net.http.HttpResponse.ResponseInfo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.User;

import com.example.demo.exception.Userserviceexception;
import com.example.demo.service.Userservice;
import com.example.demo.service.emailsender;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;


@CrossOrigin(origins = "http://localhost:5173")

@RestController
public class Usercontroller {
	@Autowired
	Userservice userservice;
@PostMapping("user/register")
	ResponseEntity registeruser(@RequestBody User user) {
	
		userservice.saveuser(user);
		return new ResponseEntity("user is successfully registered", HttpStatus.CREATED);
	
		
		
	}

@GetMapping("users")
ResponseEntity getalluser() {
	return new ResponseEntity(userservice.getalluser(),HttpStatus.OK);
}


}



 



