package com.sathyalabmanual.java8;

import java.util.*;
import java.util.stream.Collectors;

public class Product {
    

    public static void main(String[] args) {
        List<ProductClient> productList = Arrays.asList(
            new ProductClient(1001, "Sugar", 120),
            new ProductClient(8974, "Salt", 87),
            new ProductClient(3546, "Pepper", 789),
            new ProductClient(4566, "Rice", 1800),
            new ProductClient(1003, "Coffee", 167),
            new ProductClient(1878, "CookingOil", 1768),
            new ProductClient(1008, "Chocolate", 90),
            new ProductClient(1009, "Cooldrink", 99)
        );

        System.out.println("Ascending order of Product ID:");
        productList.stream()
            .sorted(Comparator.comparingInt(p -> p.proId))
            .forEach(System.out::println);

        System.out.println("Descending order of Product Price:");
        productList.stream()
            .sorted((p1, p2) -> Double.compare(p2.proPrice, p1.proPrice))
            .forEach(System.out::println);

        System.out.println("Price > 100, sorted ascending by price:");
        productList.stream()
            .filter(p -> p.proPrice > 100)
            .sorted(Comparator.comparingDouble(p -> p.proPrice))
            .forEach(System.out::println);

        System.out.println("Price between 100-200, sorted descending:");
        productList.stream()
            .filter(p -> p.proPrice >= 100 && p.proPrice <= 200)
            .sorted((p1, p2) -> Double.compare(p2.proPrice, p1.proPrice))
            .forEach(System.out::println);

        System.out.println("Price > 10000, reduced by 20%, sorted ascending:");
        productList.stream()
            .filter(p -> p.proPrice > 10000)
            .map(p -> new ProductClient(p.proId, p.proName, p.proPrice * 0.8))
            .sorted(Comparator.comparingDouble(p -> p.proPrice))
            .forEach(System.out::println);

        System.out.println("Maximum price product:");
        productList.stream()
            .max(Comparator.comparingDouble(p -> p.proPrice))
            .ifPresent(System.out::println);
        System.out.println("Print the minimum price product");
        productList.stream()
         		   .min(Comparator.comparingDouble(p->p.proPrice))
         		   .ifPresent(System.out::println);
    }
}
