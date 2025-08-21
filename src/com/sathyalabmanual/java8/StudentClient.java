package com.sathyalabmanual.java8;

public class StudentClient {
private String name;
private Double avgMarks;
public StudentClient(String name, Double avgMarks) {
	super();
	this.name = name;
	this.avgMarks = avgMarks;
}
@Override
public String toString() {
	return "StudentClient [name=" + name + ", avgMarks=" + avgMarks + "]";
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public Double getAvgMarks() {
	return avgMarks;
}
public void setAvgMarks(Double avgMarks) {
	this.avgMarks = avgMarks;
}

}
