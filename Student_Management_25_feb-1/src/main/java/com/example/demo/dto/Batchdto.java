package com.example.demo.dto;

public class Batchdto {

private String Bname;
private String timing;
private String Startdate;
private int cid;
private int fees;

public String getBname() {
	return Bname;
}
public void setBname(String bname) {
	Bname = bname;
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
public int getCid() {
	return cid;
}
public void setCid(int cid) {
	this.cid = cid;
}



}
