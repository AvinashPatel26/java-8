package com.sathya.java8;
import java.util.*;
public class ListMap {
public static void main(String[] args) {
	Map<String, Integer> name = Map.of("Mohan",23,"Avinash",21,"Bhushan",21);
	System.out.println("The names and respective ages are");
	name.forEach((k,v)-> System.out.println("name "+k+" age "+v));
	
	
}
}
