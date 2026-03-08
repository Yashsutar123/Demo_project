package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Trainerdto;
import com.example.demo.service.Trainerdtoservice;

@RestController
public class Trainerdtocontroller {
	@Autowired
	Trainerdtoservice trainerdtoservice;
	@PostMapping("trainer")
ResponseEntity Addtrainer(@RequestBody Trainerdto dto) {
		trainerdtoservice.savetrainer(dto);
	return new ResponseEntity("trainer added successfully", HttpStatus.CREATED);
}
	@GetMapping("trainers")
	ResponseEntity Getalltrainers() {
		return new ResponseEntity(trainerdtoservice.getalltrainer(),HttpStatus.OK);
	}
	
	@GetMapping("assign/{bid}/{tid}")
	ResponseEntity assigntrainerbatch(@PathVariable int bid, @PathVariable int tid) {
		trainerdtoservice.assign(bid, tid);
		return new ResponseEntity(HttpStatus.CREATED);
	}
	@GetMapping("assigns/{bid}/{tid}")
	ResponseEntity assignbatchestotrainer(@PathVariable List<Integer>bid, @PathVariable int tid) {
		trainerdtoservice.assign(bid, tid);
		return  new ResponseEntity("batches assined to trainer id"+tid,HttpStatus.CREATED);
	}
}
