package com.sathyalabmanual.java8;

import java.util.List;

public class CompanyData {
public static void main(String[] args) {
	List<String> companies = List.of("google","tcs","infosys","amazon","oracle","sathyatech");
companies.forEach(company->System.out.println(company));
	}
}
