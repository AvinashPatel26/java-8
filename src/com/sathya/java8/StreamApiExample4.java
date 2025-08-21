package com.sathya.java8;

import java.util.List;
import java.util.Optional;

public class StreamApiExample4 {
public static void main(String[] args) {
	List<String> names = List.of("sathya","vamishi","lohit","raju","roja");
	Optional<String> optionalData = names.stream()
										 .filter(name-> name.startsWith("z"))
										 .findFirst();
	if (optionalData.isPresent()) {
		String name = optionalData.get();
		System.out.println(name);
	} else {
		System.out.println("Data is not present with method condition");
	}
	optionalData.ifPresent(name->System.out.println(name));
	
//	String res = optionalData.orElse("no name found");
//	System.out.println(res);
	
	String res = optionalData.orElseThrow(()-> new RuntimeException("No name found with orElseThrow"));
	optionalData.ifPresentOrElse(name->System.out.println(name),
			()-> System.out.println("No name found"));
}
}
