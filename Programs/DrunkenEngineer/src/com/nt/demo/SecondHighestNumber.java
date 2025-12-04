package com.nt.demo;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SecondHighestNumber {

	public static void main(String[] args) {
		//using java8 streams
		Integer arr[]= {12,16,45,11,18,22,19,20,45,19};

		Integer result = Arrays.stream(arr)
		.distinct() //remove all duplicate numbers
		.sorted(Comparator.reverseOrder())
		.skip(1) //skip the highest number
		.findFirst()
		.get();
		
		System.out.println("Second highest number is:: "+result);
		
		// alternative approach
		List<Integer> list = Arrays.asList(arr);
		
		List<Integer> reverseList = list.stream().distinct().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println("Second highest number is:: "+reverseList.get(1));
		
		// alternative approach
		Optional<Integer> first = list.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst();
		System.out.println("Second highest number is:: "+first.get());
	}

}
