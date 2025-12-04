package com.nt.stream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class SortingUsingCustomizedSortingMethodStream {

	public static void main(String[] args) {
		List<Integer> numbers = new ArrayList<>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		numbers.add(50);
		System.out.println("Before customized sorting: "+numbers);
		numbers = numbers.stream().sorted((s2,s1) ->
		s1.compareTo(s2)).collect(Collectors.toList());
		System.out.println("After customized sorting");
		System.out.println("Sorting Bigger to smaller number:");
		System.out.println(numbers);
		
		numbers.stream().sorted(Collections.reverseOrder()).forEach(System.out::println);;

		
		
		
		

	}

}
