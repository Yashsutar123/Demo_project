package com.example.demo.controller;

import java.net.ResponseCache;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import com.example.demo.entity.Course;
import com.example.demo.service.CourseService;
@CrossOrigin(origins = "*")
@RestController
public class Coursecontroller {
	@Autowired
	CourseService courseservice;
	@PostMapping("course")
ResponseEntity Addcourse(@RequestBody Course c) {
		courseservice.Addcourse(c);
		return new ResponseEntity("course added", HttpStatus.CREATED);
	
}
	@GetMapping("courses")
	ResponseEntity getallcourses() {
		return new ResponseEntity(courseservice.getall(),HttpStatus.OK);
	}
	
}
