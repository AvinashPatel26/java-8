package com.sathya.java8;

import java.util.List;

public class ListOfEmployees {
	public static void main(String[] args) {
		List<String> companies = List.of("Facebook","Google","Microsoft","Amazon","Apple","Nvidia");
		companies.forEach(name -> System.out.println(name));
		List<Employee> employee = List.of(new Employee(101,"Ratan",100000.45),
				new Employee(1002, "Avinash", 34567.00),
				new Employee(1003, "Bhushan",468787.00));
		employee.forEach(Employee -> System.out.println(Employee));
		
	}
}
