package com.sathyalabmanual.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class BookData2 {
	 public static void main(String[] args) {
		 List<Book> books = Arrays.asList(
		            new Book(678, "Corejava", "James Gosling", 645.5),
		            new Book(658, "Advjava", "Sathya", 455.8),
		            new Book(343, "Spring", "Rod Johnson", 123.5),
		            new Book(543, "Spring Boot", "Ram", 899.5),
		            new Book(987, "MicroServices", "Ratan", 1250.0)
		        );

		
		 System.out.println("1. Sort in asacending order of id");
	        books.stream()
	             .sorted(Comparator.comparingInt(Book::getId))
	             .forEach(System.out::println);
	        System.out.println();

	        System.out.println("2. Sort in descending order of price");
	        books.stream()
	             .sorted(Comparator.comparingDouble(b -> -b.getPrice()))
	             .forEach(System.out::println);
	        System.out.println();

	        System.out.println("3. sort in ascending order of name");
	        books.stream()
	             .sorted(Comparator.comparing(Book::getName))
	             .forEach(System.out::println);
	        System.out.println();

	        System.out.println("4. sort in descending order of author");
	        books.stream()
	             .sorted(Comparator.comparing(Book::getAuthor).reversed())
	             .forEach(System.out::println);
	        System.out.println();

	        System.out.println("5. Print the maximum price of the book");
	        books.stream()
	             .max(Comparator.comparingDouble(Book::getPrice))
	             .ifPresent(System.out::println);

	        System.out.println("6. print the mimimum price of the book");
	        books.stream()
	             .min(Comparator.comparingDouble(Book::getPrice))
	             .ifPresent(System.out::println);
	    }
	 }

