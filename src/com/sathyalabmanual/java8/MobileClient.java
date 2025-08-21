package com.sathyalabmanual.java8;

public class MobileClient {
private String name;
private String color;
private Double price;
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getColor() {
	return color;
}
public void setColor(String color) {
	this.color = color;
}
public Double getPrice() {
	return price;
}
public void setPrice(Double price) {
	this.price = price;
}
public MobileClient(String name, String color, Double price) {
	super();
	this.name = name;
	this.color = color;
	this.price = price;
}
@Override
public String toString() {
	return "MobileClient [name=" + name + ", color=" + color + ", price=" + price + "]";
}

}
