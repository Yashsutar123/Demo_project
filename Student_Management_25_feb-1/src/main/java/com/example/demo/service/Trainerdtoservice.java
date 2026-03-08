package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.Trainerdto;
import com.example.demo.entity.Trainer;

public interface Trainerdtoservice {
void savetrainer(Trainerdto dto);
List<Trainer> getalltrainer();
void assign(int bid, int tid);
void assign(List<Integer>bid,int tid);
}
