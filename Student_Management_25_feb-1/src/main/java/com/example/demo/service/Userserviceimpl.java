package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.exception.Userserviceexception;
import com.example.demo.repository.Userrepo;

@Service
public class Userserviceimpl implements Userservice{
@Autowired
	Userrepo userrepo;
@Autowired
emailsender es;
	@Override
	public void saveuser(User user) {
 Boolean b=userrepo.existsByEmail(user.getEmail());
 Boolean b1=userrepo.existsByMobileno(user.getMobileno());
	if (b==true || b1==true) { 
		throw new Userserviceexception("Email or Mobile Number is already registered", HttpStatus.CONFLICT);
		
	}
	
	     userrepo.save(user);

	}
	@Override
	public List<User> getalluser() {
		
		return userrepo.findAll();
	}
	
	

}
