package com.example.demo.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

@Entity
public class Batch {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
private String name;
private String timing;
private String Startdate;
private int fees;
@JoinColumn(name = "Course_id", referencedColumnName = "id")
@ManyToOne(cascade = CascadeType.ALL)
@JsonIgnore
private Course course;
@ManyToMany(mappedBy = "batches")
@JsonIgnore
private List<Trainer>trainers;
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
public String getTiming() {
	return timing;
}
public void setTiming(String timing) {
	this.timing = timing;
}
public String getStartdate() {
	return Startdate;
}
public void setStartdate(String startdate) {
	Startdate = startdate;
}
public int getFees() {
	return fees;
}
public void setFees(int fees) {
	this.fees = fees;
}
public Course getCourse() {
	return course;
}
public void setCourse(Course course) {
	this.course = course;
}
public List<Trainer> getTrainers() {
	return trainers;
}
public void setTrainers(List<Trainer> trainers) {
	this.trainers = trainers;
}


}
