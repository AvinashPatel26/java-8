package com.sathya.java8;
import java.util.*;
public class ListOfPincodes {
public static void main(String[] args) {
	System.out.println("The enntered list of pincodes is");
	List<Integer> pincodes = List.of(226005,223009,285205);
	pincodes.forEach(pincode -> System.out.println(pincode));
}
}
