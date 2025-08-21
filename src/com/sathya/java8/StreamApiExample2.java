package com.sathya.java8;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamApiExample2 {
public static void main(String[] args) {
	List<Integer> marks = List.of(45, 89, 76, 45, 25, 90, 18, 55, 32, 76, 90);
	System.out.println("**filter marks greater than 60");
	marks.stream()
		 .filter(mark-> mark>=60)
		 .forEach(mark->System.out.println(mark));
	System.out.println("** Filter marks between 10 to 40");
	marks.stream()
		 .filter(mark-> mark>=10 && mark<=40)
		 .forEach(mark->System.out.println(mark));
	System.out.println("** add grace marks");
	marks.stream()
		 .map(mark-> mark+5)
		 .forEach(mark-> System.out.println(mark));
	System.out.println("** filter marks by >50 and decrease by -4");
	marks.stream()
		 .filter(mark-> mark>50)
		 .map(mark->mark+4)
		 .forEach(mark-> System.out.println(mark));
	System.out.println("** collect failed marks");
		 List<Integer> failedMarks= marks.stream()
				 						 .filter(mark-> mark<35)
				 						 .collect(Collectors.toList());
		 System.out.println(failedMarks);
		System.out.println("**Store paassed into new set");
		Set<Integer> setMarks = marks.stream()
									 .filter(mark-> mark>=35)
									 .collect(Collectors.toSet());
		System.out.println(setMarks);
		 
		System.out.println("** bonus marks");
		marks.stream()
			 .filter(mark-> mark<50)
			 .map(mark->mark+5)
			 .forEach(mark->System.out.println(mark));
		
}
}
