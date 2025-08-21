package com.sathyalabmanual.java8;

public class FruitClient {
private String name;
private Integer quantity;
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public Integer getQuantity() {
	return quantity;
}
public void setQuantity(Integer quantity) {
	this.quantity = quantity;
}
@Override
public String toString() {
	return "FruitClient [name=" + name + ", quantity=" + quantity + "]";
}
public FruitClient(String name, Integer quantity) {
	super();
	this.name = name;
	this.quantity = quantity;
}

}
