package com.nt.demo;

import java.util.Map;
import java.util.stream.Collectors;

public class StreamOnString {
	/*
	 * using streams
	 *find vowels & their count in the string
	 *find duplicates in the string */

	public static void main(String[] args) {
		String input = "hello hello";
		
		long count = input.chars().filter((x)-> {
			return (x =='a'||x =='e'||x =='i'||x =='o'||x =='u');
		}).count();
		System.out.println("no. of vowels:: "+count);
		
		Map<String, Long> out= input.chars().mapToObj(x ->(char)x)
		.collect(Collectors.groupingBy(Object::toString,
				Collectors.counting()));
		
		out.forEach((key,value)->System.out.println(key + value));
		}

}
