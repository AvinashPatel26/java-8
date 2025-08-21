package com.sathyalabmanual.java8;

import java.util.Map;
import java.util.Set;

public class PinCodes {
public static void main(String[] args) {
	Set<Integer> pincodes = Set.of(500078,500071,500018,500034,523302);
	pincodes.forEach(pincode->System.out.println(pincode));
}
}
