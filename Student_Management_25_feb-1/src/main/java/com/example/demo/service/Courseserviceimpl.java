package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.demo.entity.Batch;
import com.example.demo.entity.Course;
import com.example.demo.repository.Batchrepo;
import com.example.demo.repository.Courserepo;
@Service
public class Courseserviceimpl implements CourseService {
   @Autowired
	Courserepo cr;
	@Override
	public void Addcourse(Course c) {
		cr.save(c);
		
		
	}
	@Override
	public List<Course> getall() {
		
		return cr.findAll();
	}

}
