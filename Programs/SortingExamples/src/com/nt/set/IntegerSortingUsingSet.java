package com.nt.set;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class IntegerSortingUsingSet {

	public static void main(String[] args) {
		Integer[] intArray=new Integer[] {9, 88, 423, 3, 345, 5, 1, 789, 7, 8 };
		Set<Integer> integerSet= new HashSet<>(Arrays.asList(intArray));
		System.out.println("Before Sorting Set ...");
		integerSet.forEach(System.out::println);
		
		Set<Integer> sortedIntegerSet = integerSet.stream()
				.sorted(Comparator.naturalOrder())
				.collect(Collectors.toCollection(LinkedHashSet::new));
		System.out.println("After Sorting Set in natural order ...");
		sortedIntegerSet.forEach(System.out::println); 
		
		Set<Integer> sortedIntegerSetrev = integerSet.stream()
				.sorted(Comparator.reverseOrder())
				.collect(Collectors.toCollection(LinkedHashSet::new));
		System.out.println("After Sorting Set in reverse order ...");
		sortedIntegerSetrev.forEach(System.out::println);
		
	}

}
