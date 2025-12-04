package com.sajid.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

public class SeparateEvenOdd {

	public static void main(String[] args) {
		List<Integer> listOfIntegers = Arrays.asList(71, 18, 42, 21, 67, 32, 95, 14, 56, 87);
	/*	Map<Boolean, List<Integer>> map = listOfIntegers.stream().collect(Collectors.groupingBy(i -> i % 2 == 0));
		Set<Entry<Boolean,List<Integer>>> set = map.entrySet();
		
		for(Entry<Boolean, List<Integer>> entry : set) {
			System.out.println("--------------");
			if(entry.getKey()) {
				System.out.println("Even numbers are");
			}else {
				System.out.println("Odd numbers are");
			}
			System.out.println("--------------");
			List<Integer> list = entry.getValue();
			
			for(int i : list) {
				System.out.println(i);
			}
		}
		// Alternative
	/*	List<Integer> evens = listOfIntegers.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());
		List<Integer> odds = listOfIntegers.stream().filter(i -> i % 2 == 1).collect(Collectors.toList());
		System.out.println(evens);
		System.out.println(odds); */
		
		// alternative
	/*	Map<Boolean, List<Integer>> partitions = listOfIntegers.stream()
			    .collect(Collectors.partitioningBy(x -> x % 2 == 0));
			List<Integer> evens = partitions.get(true);
			List<Integer> odds = partitions.get(false);
			System.out.println(evens);
			System.out.println(odds); */
		
		List<Integer> ints = Arrays.asList(3,4,2,5,6,7,4,5);
		List<Integer> oddList = new ArrayList<>();
		List<Integer> evenList = new ArrayList<>();

		for (Integer i : ints) {
		    if (i % 2 == 0) {
		        evenList.add(i);
		    } else {
		        oddList.add(i);
		    }
		}
		System.out.println(oddList);
		System.out.println(evenList);
	}

}
