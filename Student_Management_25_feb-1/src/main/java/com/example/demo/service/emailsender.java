package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

@Service
public class emailsender {
	@Autowired
	JavaMailSender javaMailSender;
public void sendmail(String email) {
	SimpleMailMessage m = new SimpleMailMessage();
	m.setTo(email);
	m.setFrom("yashsutar19984@gmail.com");
	m.setSubject("Amit IT registration");
	m.setText("You have successfully registered on the Amit it website");
	
	javaMailSender.send(m);
}
}
