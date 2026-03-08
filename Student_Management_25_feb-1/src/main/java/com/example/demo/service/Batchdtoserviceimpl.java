package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.Batchdto;
import com.example.demo.entity.Batch;
import com.example.demo.entity.Course;
import com.example.demo.repository.Batchrepo;
import com.example.demo.repository.Courserepo;
@Service
public class Batchdtoserviceimpl implements Batchdtoservice {
	@Autowired
Courserepo courserepo;
	@Autowired
	Batchrepo batchrepo;
	@Override
	public void addbatches(Batchdto dto) {
	Batch b = new Batch();
	b.setName(dto.getBname());
	b.setTiming(dto.getTiming());
	b.setStartdate(dto.getStartdate());
	b.setFees(dto.getFees());
	

	Optional<Course> optional=courserepo.findById(dto.getCid());
		b.setCourse(optional.get());
		batchrepo.save(b);
		
	}
	@Override
	public void Addallbatches(List<Batchdto> dto) {
		for(Batchdto d :dto) {
			Batch b = new Batch();
			b.setName(d.getBname());
			b.setTiming(d.getTiming());
			b.setStartdate(d.getStartdate());
			b.setFees(d.getFees());
			Optional<Course> optional=courserepo.findById(d.getCid());
			b.setCourse(optional.get());
			batchrepo.save(b);
		}
		
		
		
	}
	@Override
	public List<Batch> getallbatches() {
		
		return batchrepo.findAll();
	}

}
