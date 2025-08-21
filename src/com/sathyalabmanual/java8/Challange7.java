package com.sathyalabmanual.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Challange7 {
	public static void main(String[] args) {
		Map<String, List<String>> employeeSkills = new HashMap<>();
		employeeSkills.put("Ratan", Arrays.asList("Java","Python","SQL"));
		employeeSkills.put("Sathya", Arrays.asList("Spring","SpringBoot","MicroServices"));
		employeeSkills.put("Kb", Arrays.asList("Java",".net","React"));
		employeeSkills.put("Sravya", Arrays.asList("Java", "SQL"));
		employeeSkills.put("Chandu", Arrays.asList("C++","Python","javaScript"));

		long uniqueSkillsCount =  employeeSkills.values().stream()      			 
				.distinct()
				.count();
		System.out.println(uniqueSkillsCount);

		System.out.println("2. possess a specific skill");
		String search = "Java";
		employeeSkills.entrySet().stream()
		.filter(e -> e.getValue().contains(search))
		.forEach(e->System.out.println(e.getKey()));

		System.out.println("4. identify the employees with highest number of skills");
		Map.Entry<String, List<String>> maxSkills = employeeSkills.entrySet().stream()
				.max(Comparator.comparingInt(e->e.getValue().size()))
				.get();
		System.out.println(maxSkills.getKey()+" " +maxSkills.getValue());

System.out.println(" Employee with lowest number of skills");
		Map.Entry<String, List<String>> minSkills = employeeSkills.entrySet().stream()
				.min(Comparator.comparingInt(e -> e.getValue().size()))
				.get();
		System.out.println(minSkills);
	}
}
