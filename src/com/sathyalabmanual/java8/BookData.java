package com.sathyalabmanual.java8;

import java.util.List;

public class BookData {
public static void main(String[] args) {
	List<BookClient> books = List.of(new BookClient(678, "CoreJava", "James Gosling", 645.5),
			new BookClient(658, "Advjava", "Sathya", 455.8),
			new BookClient(343, "Spring", "Rod Johnson", 123.5),
			new BookClient(543, "Spring Boot", "KB", 899.5),
			new BookClient(987, "MicroServices", "Ratan", 1250.00));
	books.forEach(book->System.out.println(book));
}
}
