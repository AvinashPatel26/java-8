package com.sathyalabmanual.java8;

public class BottleClient {
private String name;
private String color;
private String type;
private Double price;
public BottleClient(String name, String color, String type, Double price) {
	super();
	this.name = name;
	this.color = color;
	this.type = type;
	this.price = price;
}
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
public String getType() {
	return type;
}
public void setType(String type) {
	this.type = type;
}
public Double getPrice() {
	return price;
}
public void setPrice(Double price) {
	this.price = price;
}
@Override
public String toString() {
	return "BottleClient [name=" + name + ", color=" + color + ", type=" + type + ", price=" + price + "]";
}

}
