package com.sathyalabmanual.java8;

public class Products {
private Integer proId;
private String proName;
private Integer proPrice;
public Integer getProId() {
	return proId;
}
public void setProId(Integer proId) {
	this.proId = proId;
}
public String getProName() {
	return proName;
}
public void setProName(String proName) {
	this.proName = proName;
}
public Integer getProPrice() {
	return proPrice;
}
public void setProPrice(Integer proPrice) {
	this.proPrice = proPrice;
}
public Products(Integer proId, String proName, Integer proPrice) {
	super();
	this.proId = proId;
	this.proName = proName;
	this.proPrice = proPrice;
}
@Override
public String toString() {
	return "Products [proId=" + proId + ", proName=" + proName + ", proPrice=" + proPrice + "]";
}

}
