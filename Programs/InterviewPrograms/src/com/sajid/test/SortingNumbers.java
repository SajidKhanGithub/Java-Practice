package com.sajid.test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortingNumbers {
	public static void main(String[] args) {
		List<Integer> unSortedList = Arrays.asList(12,23,3,5,3,-1,17);
		
		List<Integer> sortedList = unSortedList.stream().sorted().collect(Collectors.toList());
		System.out.println("In ascending order: "+sortedList);
		
		List<Integer> sortedList1 = unSortedList.stream().distinct().sorted().collect(Collectors.toList());
		System.out.println("In ascending order with distinct numbers: "+sortedList1);
		
		List<Integer> dl = unSortedList.stream()
				.sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println("In descending order: "+dl);
	}

}
