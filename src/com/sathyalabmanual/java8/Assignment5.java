package com.sathyalabmanual.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;


public class Assignment5 {
public static void main(String[] args) {
	List<Book> books = Arrays.asList(new Book(678,"corejava","James Gosling",645.5),
			new Book(658, "Advjava", "Sathya", 455.8),
			new Book(343,"Spring" ,"Rod johnson", 123.5),
			new Book(543, "Spring Boot", "Ram", 899.5),
			new Book(987, "MicroServices", "Ratan", 1250.0));
	System.out.println("1. print the ascending order of the id");
	books.stream()
		 .sorted(Comparator.comparing(b->b.getId()))
		 .forEach(e->System.out.println(e));
	
	System.out.println("2. descending order of price");
	books.stream()
      .sorted(Comparator.comparingDouble(Book::getPrice).reversed())
	.forEach(System.out::println);
	
	System.out.println("3. print the ascending order of the name");
	books.stream()
	.sorted(Comparator.comparing(Book::getName))
	.forEach(System.out::println);
	
	System.out.println("4. print the descending order of the author");
	books.stream()
		 .sorted(Comparator.comparing(Book::getAuthor).reversed())
		 .forEach(System.out::println);
	
	System.out.println("5. print the maximum price book");
	books.stream()
	.max(Comparator.comparingDouble(Book::getPrice))
	.ifPresent(System.out::println);
	
	System.out.println("6. print the minimum price of the book");
	books.stream()
	.min(Comparator.comparingDouble(Book::getPrice))
	.ifPresent(System.out::println);
}
}
