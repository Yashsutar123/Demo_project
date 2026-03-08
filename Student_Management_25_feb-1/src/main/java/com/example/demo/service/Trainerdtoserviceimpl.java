package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.Trainerdto;
import com.example.demo.entity.Batch;
import com.example.demo.entity.Trainer;
import com.example.demo.repository.Batchrepo;
import com.example.demo.repository.Trainerrepo;
@Service
public class Trainerdtoserviceimpl implements Trainerdtoservice{
	@Autowired
Batchrepo batchrepo;
	@Autowired
	Trainerrepo trainerrepo;
	@Override
	public void savetrainer(Trainerdto dto) {
		Trainer t= new Trainer();
		t.setName(dto.getTname());
		t.setExp(dto.getTexp());
		t.setEducation(dto.getEducation());
		t.setAge(dto.getTage());
		trainerrepo.save(t);
		
		
		
		
	}
	@Override
	public List<Trainer> getalltrainer() {
		// TODO Auto-generated method stub
		return trainerrepo.findAll();
	}
	@Override
	public void assign(int bid, int tid) {
		Batch b=batchrepo.findById(bid).get();
		List<Batch>batch=new ArrayList<>();
		batch.add(b);
		
		Trainer t=trainerrepo.findById(tid).get();
		t.setBatches(batch);
		trainerrepo.save(t);
		
		List<Trainer>trainer=new ArrayList<>();
		trainer.add(t);
		b.setTrainers(trainer);
         batchrepo.save(b);
		
		
	}
	@Override
	public void assign(List<Integer> bid, int tid) {
		List<Batch>batch1= new ArrayList<>();
		for(Integer b : bid) {
			Batch batch=batchrepo.findById(b).get();	
			batch1.add(batch);
		}
		Trainer trainer=trainerrepo.findById(tid).get();
		trainer.setBatches(batch1);
		trainerrepo.save(trainer);
	}

}
