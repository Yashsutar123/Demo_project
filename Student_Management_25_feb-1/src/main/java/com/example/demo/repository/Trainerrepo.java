package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Trainer;
@Service
public interface Trainerrepo extends JpaRepository<Trainer, Integer>{

}
