package com.sathya.java8;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamApiExample1 {
public static void main(String[] args) {
	List<String> names = List.of("ratan","sathya","raju","rani","anu","raju","rani");
	System.out.println("** Filter the names start with r and print it **");
	names.stream()
		 .filter(name-> name.startsWith("r"))
		 .forEach(name-> System.out.println(name));
	System.out.println("** Filter the names start with r and length is 4");
	names.stream()
		 .filter(name-> name.startsWith("r") && name.length()==4)
		 .forEach(name-> System.out.println(name));
	System.out.println("** add the it in all names ");
	names.stream()
		 .map(name-> name+"it")
		 .forEach(name-> System.out.println(name));
	System.out.println("** Filter the names end with a and add soft");
	names.stream()
		 .filter(name-> name.endsWith("a"))
		 .map(name-> name+"soft")
		 .forEach(name-> System.out.println(name));
	System.out.println("** Start with r and add in set");
	Set <String> setNames = names.stream()
		 .filter(name-> name.startsWith("r"))
		 .collect(Collectors.toSet());
	System.out.println(setNames);
	
	System.out.println("** add in list");
	List<Integer> lengths = names.stream()
								 .map(name-> name.length())
								 .collect(Collectors.toList());
	System.out.println(lengths);
	
	System.out.println("*** counting the number of elements");
	long count= names.stream()
					 .filter(name-> name.startsWith("r"))
					 .count();
	System.out.println("The count of name start with r ..."+count);
	
	long distinctCount = names.stream()
							  .filter(name-> name.startsWith("r"))
							  .distinct()
							  .count();
	System.out.println("The distinct count is ..."+ distinctCount);
}
}
