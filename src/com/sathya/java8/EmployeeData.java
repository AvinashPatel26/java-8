package com.sathya.java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EmployeeData 
{

	public static void main(String[] args) 
	{
		List<Employee> employees = Arrays.asList(
				new Employee(1002,"aaa",1000.45),
				new Employee(1001,"bhushan",10000.45),
				new Employee(1005,"mohan",50000.56),
				new Employee(1003,"Avinash",32628.89),
				new Employee(1004,"Khushi",34542.68));

		System.out.println("**1 sorting based on id and printing it");
		employees.stream() .sorted((e1,e2)->e1.getId().compareTo(e2.getId()))
		.forEach(employee->System.out.println(employee));

		System.out.println("**2 ");
		/* logics here*/
		System.out.println("**3 Filter the data salary>25000 sort in descending order and print it");
		employees.stream()
		.filter(employee-> employee.getSalary()>25000)
		.sorted((s1,s2)-> s1.getSalary().compareTo(s2.getSalary()))
		.forEach(employee-> System.out.println(employee));
		System.out.println("**4. employee salary<25k sort in ascending order and print");
		employees.stream()
		.filter(employee-> employee.getSalary()<25000)
		.sorted((s1,s2)->s1.getSalary().compareTo(s2.getSalary()))
		.forEach(name-> System.out.println(name));
		System.out.println("**5. Printing the max employee based on salary");
		Employee maxEmp =employees.stream()
				.max((e1,e2)->e1.getSalary().compareTo(e2.getSalary()))
				.get();
		System.out.println(maxEmp);

		System.out.println("**6 Printing the min employee based on salary");
		Employee minEmp = employees.stream()
				.min((e1,e2)->e1.getSalary().compareTo(e2.getSalary()))
				.get();
		System.out.println(minEmp);
		
		

	}
}
