package com.sathyalabmanual.java8;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Bottle {
public static void main(String[] args) {
	List<BottleClient> bottles = List.of(new BottleClient("Orange juice", "orange", "plastic", 125.45),
			new BottleClient("red wine", "red", "glass", 1467.23),
			new BottleClient("teaflask", "silver", "stainless steel", 1230.45),
			new BottleClient("spring water", "red", "plastic", 200.45),
			new BottleClient("lemon soda", "orange", "plastic", 239.34),
			new BottleClient("green tea", "silver", "glass", 678.34),
			new BottleClient("apple cidar", "red", "glass", 899.23));
	System.out.println("1. retrieve all the bottles that are of red color");
	bottles.stream()
		   .filter(bottle->bottle.getColor().equalsIgnoreCase("red"))
		   .forEach(System.out::println);
	
	System.out.println("2. Filter by price range: get all bottles with a price greater than $500");
	bottles.stream()
		   .filter(bottle->bottle.getPrice()>500)
		   .forEach(System.out::println);
	System.out.println("3. filter by type");
	bottles.stream()
			.filter(bottle->bottle.getType().equalsIgnoreCase("glass"))
			.forEach(System.out::println);
	System.out.println("4. Map to prices");
	List<Double> collectByPrice = bottles.stream()
			.map(bottle-> bottle.getPrice())
			.collect(Collectors.toList());
	System.out.println(collectByPrice);
	
	System.out.println("5. Map to names");
	List<String> collectByNames = bottles.stream()
		   .map(bottle-> bottle.getName())
		   .collect(Collectors.toList());
	System.out.println(collectByNames);
	
	System.out.println("7. calculate total price");
	Double costBottles = bottles.stream()
		   .map(bottle-> bottle.getPrice())
		   .reduce((b1,b2)->b1+b2)
		   .get();
	System.out.println(costBottles);
	
	System.out.println("8. Finding maximum price");
	 BottleClient max = bottles.stream()
	.max((b1,b2)->b1.getPrice().compareTo(b2.getPrice()))
	.get();
	System.out.println(max);
	
	System.out.println("9. Find minimum price");
	BottleClient min = bottles.stream()
							  .min((b1,b2)-> b1.getPrice().compareTo(b2.getPrice()))
							  .get();
	System.out.println(min);
	
	System.out.println("10. Filter bottles made of glass then calculate the total price");
	Double totalPrice = bottles.stream()
							   .filter(bottle->bottle.getType().equalsIgnoreCase("glass"))
							   .map(bottle->bottle.getPrice())
							   .reduce((b1,b2)-> b1+b2)
							   .get();
	System.out.println("11. filter red bottles map prices then calculate the average");
	Double amount = bottles.stream()
			   .filter(bottle->bottle.getColor().equalsIgnoreCase("red"))
			   .map(bottle->bottle.getPrice())
			   .reduce((b1,b2)-> b1+b2)
			   .get();
				
	Long count = bottles.stream()
						    .filter(bottle-> bottle.getColor().equalsIgnoreCase("red"))
						    .map(bottle->bottle.getPrice())
						    .count();
	Double average = amount/count;
	System.out.println(average);
	
	System.out.println("12. filter bottles that are orange and made of plastic, then count them");
	long count2 = bottles.stream()
		   .filter(bottle-> bottle.getColor().equalsIgnoreCase("orange") && bottle.getType().equalsIgnoreCase("plastic"))
		   .count();
	System.out.println(count2);
}
}
