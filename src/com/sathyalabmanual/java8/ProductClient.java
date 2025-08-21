package com.sathyalabmanual.java8;

public class ProductClient {
	int proId;
    String proName;
    double proPrice;

    public ProductClient(int proId, String proName, double proPrice) {
        this.proId = proId;
        this.proName = proName;
        this.proPrice = proPrice;
    }

    @Override
    public String toString() {
        return "Product ID: " + proId + ", Name: " + proName + ", Price: " + proPrice;
    }

}
