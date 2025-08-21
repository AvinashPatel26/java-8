package com.sathyalabmanual.java8;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Assignment8 {
    public static void main(String[] args) {
        List<Products> products = new ArrayList<Products>(List.of(
                new Products(1, "pen", 100),
                new Products(2, "car", 30000),
                new Products(2, "charger", 300),
                new Products(2, "Mobile", 10000),
                new Products(3, "chair", 400),
                new Products(3, "laptop", 400),
                new Products(3, "laptop", 30000),
                new Products(3, "laptop", 40000),
                new Products(4, "fan", 900)
        ));

        
        products.sort(Comparator.comparing(Products::getProId)
                .thenComparing(Products::getProName)
                .thenComparing(Products::getProPrice)
        );

        // Optionally print the sorted list
        for (Products product : products) {
            System.out.println(product);
        }
    }
}
