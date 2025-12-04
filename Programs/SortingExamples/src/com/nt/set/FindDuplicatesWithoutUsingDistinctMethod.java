package com.nt.set;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class FindDuplicatesWithoutUsingDistinctMethod {

	public static void main(String[] args) {
		
		List<Integer> sourceList = Arrays.asList(1, 2, 3, 2, 4, 5, 1, 6, 5);
		TreeSet<Integer> distinctList = sourceList.stream()
		                                .collect(Collectors.toCollection(() -> new TreeSet<>()));
		// Alternative approach
		TreeSet<Integer> distinctList1 = sourceList.stream()
                .collect(Collectors.toCollection(TreeSet::new));
		System.out.println("uniqueElements using TreeSet "+distinctList);
		System.out.println(distinctList1);
		
		List<Integer> uniqueElements1 = new ArrayList<>(
			    sourceList.stream().collect(Collectors.toSet())
			);
		System.out.println("uniqueElements using Set "+uniqueElements1);
		
		List<Integer> uniqueElements2 = new ArrayList<>( new HashSet<>(sourceList) );
		System.out.println("uniqueElements using HashSet "+uniqueElements2);

		List<Integer> usingDistinct = sourceList.stream().distinct().collect(Collectors.toList());
		System.out.println("Using distinct() "+usingDistinct);
	}

}
