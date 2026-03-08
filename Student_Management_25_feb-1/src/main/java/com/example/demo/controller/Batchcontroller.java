package com.example.demo.controller;

import java.net.ResponseCache;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.StudentManagement25Feb1Application;
import com.example.demo.dto.Batchdto;
import com.example.demo.entity.Batch;
import com.example.demo.service.Batchdtoservice;
////dsfsfgdhhjhu
@RestController
public class Batchcontroller {

    private final StudentManagement25Feb1Application studentManagement25Feb1Application;
	@Autowired
	Batchdtoservice batchdtoservice;

    Batchcontroller(StudentManagement25Feb1Application studentManagement25Feb1Application) {
        this.studentManagement25Feb1Application = studentManagement25Feb1Application;
    }
    @PostMapping("batch")
	ResponseEntity Addbatches(@RequestBody  Batchdto bd) {
    	batchdtoservice.addbatches(bd);
		return new ResponseEntity("Batch added", HttpStatus.CREATED);
	}
    
    @PostMapping("batches")
    ResponseEntity Addallbatches(@RequestBody List<Batchdto> batches) {
    	batchdtoservice.Addallbatches(batches);
		return new ResponseEntity("Batch added", HttpStatus.CREATED);
	}
     
    @GetMapping("batches")
    ResponseEntity getallbatches() {
    	return new ResponseEntity(batchdtoservice.getallbatches(),HttpStatus.OK);
    }
    
}
