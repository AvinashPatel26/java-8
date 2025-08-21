package com.sathyalabmanual.java8;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class Mobile {
	public static void main(String[] args) {
		List<MobileClient> mobileClients= List.of(new MobileClient("Apple13", "Pink", 12000.00),
				new MobileClient("Apple14", "Red", 168000.00),
				new MobileClient("Apple15", "green", 75000.00),
				new MobileClient("Apple10", "silver", 90000.00),
				new MobileClient("OppoF19", "green", 8500.00),
				new MobileClient("OppoF17", "Gold", 9000.00),
				new MobileClient("Redmi", "Red", 15000.00),
				new MobileClient("Redmi", "Blue", 12000.00),
				new MobileClient("VivoY12", "Blue", 22000.00),
				new MobileClient("VivoY19", "silver", 22000.00));

		mobileClients.stream()
					 .filter(mobileClient ->mobileClient.getName().startsWith("Vivo") )
					 .forEach(mobileClient ->System.out.println(mobileClient) );
		System.out.println("3. Filter the mobile price<10000 print the data");
		mobileClients.stream()
					 .filter(mobileClient->mobileClient.getPrice()<10000.00)
					 .forEach(System.out::println);
		System.out.println("4.filter the apple mobiles and collect the data into list format ");	
		List<MobileClient> collect = mobileClients.stream()
												  .filter(mobileClient-> mobileClient.getName().startsWith("Apple") && mobileClient.getPrice()>100000)
												  .collect(Collectors.toList());
		System.out.println(collect);
		System.out.println("5. Filter the apple mobile and collect into list format");
		List<MobileClient> collectApple =	mobileClients.stream()
														 .filter(mobileClient->mobileClient.getName().startsWith("Apple"))
														 .collect(Collectors.toList());
		System.out.println(collectApple);
		System.out.println("6. Filter the oppo mobile collect the data into set format");
		Set<MobileClient> collectOppo = mobileClients.stream()
												     .filter(mobileClient->mobileClient.getName().startsWith("Oppo"))
												     .collect(Collectors.toSet());
		System.out.println(collectOppo);

		System.out.println("7. Filter the redmi mobile and print the first mobile");
		Optional<MobileClient> redmiOptional = mobileClients.stream()
				.filter(mobileClient-> mobileClient.getName().equalsIgnoreCase("redmi"))
				.findFirst();
		System.out.println(redmiOptional);
//			Optional<MobileClient> data = mobileClients.stream()
//												 .filter(mobileClient->mobileClient.getName().startsWith("samsung"))
//												 .ifPresentOrElse(mobileClient->System.out.println(mobileClient))
		System.out.println("9. Filter the apple mobile and print the 3rd mobile");
		Optional<MobileClient> firstApple = mobileClients.stream()
					 .filter(mobileClient-> mobileClient.getName().startsWith("Apple"))
					 .skip(2)
					 .findFirst();
System.out.println(firstApple);
	}
}
