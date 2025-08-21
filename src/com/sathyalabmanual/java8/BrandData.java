package com.sathyalabmanual.java8;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;import java.util.stream.Collector;
import java.util.stream.Collectors;

public class BrandData {

	public static void main(String[] args) {
		List<Brand> brands = List.of(
				new Brand("iphone", "Mobile", 85000.00),
				new Brand("Samsung", "Mobile", 65000.00),
				new Brand("Canon", "Camera", 45000.00),
				new Brand("HP Printer", "Printer", 30000.00),
				new Brand("Epson Printer", "Printer", 40000.00),
				new Brand("Redmi", "Mobile", 15000.00)
				);

		System.out.println("1. Count of products per category:");
		Map<String, Long> countProducts = brands.stream()
				.collect(Collectors.groupingBy(Brand::getType, Collectors.counting()));
		System.out.println(countProducts);

		System.out.println("2. Sum of prices per category:");
		Map<String, Double> typeItem = brands.stream()
				.collect(Collectors.groupingBy(Brand::getType, Collectors.summingDouble(Brand::getPrice)));
		System.out.println(typeItem);

		System.out.println("3. Average price per category:");
		Map<String, Double> averageCategory = brands.stream()
				.collect(Collectors.groupingBy(Brand::getType, Collectors.averagingDouble(Brand::getPrice)));
		System.out.println(averageCategory);

		System.out.println("4. Max price product per category:");
		Map<String, Optional<Brand>> maxPriceProduct = brands.stream()
				.collect(Collectors.groupingBy(
						Brand::getType,
						Collectors.maxBy(Comparator.comparingDouble(Brand::getPrice))
						));
		System.out.println(maxPriceProduct);
		System.out.println("5. Min price product per category");
		Map<String, Optional<Brand>> minPriceProduct= brands.stream().collect(Collectors.groupingBy(Brand::getType,Collectors.minBy(Comparator.comparingDouble(Brand::getPrice))));
		System.out.println(minPriceProduct);
		
	}
}
