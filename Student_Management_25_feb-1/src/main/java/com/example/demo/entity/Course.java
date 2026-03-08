package com.example.demo.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Course {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
private String name;
private String duration;
private String syllabus;
private String prereq; 
@OneToMany(mappedBy = "course")
private List<Batch> batch;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getDuration() {
	return duration;
}
public void setDuration(String duration) {
	this.duration = duration;
}

 
public String getSyllabus() {
	return syllabus;
}
public void setSyllabus(String syllabus) {
	this.syllabus = syllabus;
}
public String getPrereq() {
	return prereq;
}
public void setPrereq(String prereq) {
	this.prereq = prereq;
}
public List<Batch> getBatch() {
	return batch;
}
public void setBatch(List<Batch> batch) {
	this.batch = batch;
}


}
