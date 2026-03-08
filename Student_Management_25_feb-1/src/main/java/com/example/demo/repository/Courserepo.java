package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Course;
@Service
public interface Courserepo extends JpaRepository<Course, Integer>{

}
