package com.nt.demo;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class USTGlobalQuestions {

	public static void main(String[] args) {
		// 1. find words starting with A & collect them
		List<String> names = Arrays.asList("Amit", "Sumit", "Anil", "Ramesh", "vikash");
		names.stream().filter(s -> s.startsWith("A")).collect(Collectors.toList()).forEach(System.out::println);

		names = names.stream().filter(s -> s.startsWith("A")).collect(Collectors.toList());
		for (String name : names)
			System.out.println(name);
	}
	// 2. filter employees based on their gender
	

}
