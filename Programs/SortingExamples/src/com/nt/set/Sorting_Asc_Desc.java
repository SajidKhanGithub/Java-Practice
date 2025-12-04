package com.nt.set;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Sorting_Asc_Desc {

	public static void main(String[] args) {
		List<Integer> unsortedList = Arrays.asList(10,1,21,3,6,2);
		System.out.println("Before sorting: "+unsortedList);
		
		List<Integer> sortedListAsc = unsortedList.stream().sorted().collect(Collectors.toList());
		System.out.println("After sorting in ascending order: "+sortedListAsc);
		
		List<Integer> sortedListDesc = unsortedList.stream().sorted(Comparator.reverseOrder())
				.collect(Collectors.toList());
		System.out.println("After sorting in ascending order: "+sortedListDesc);
	}

}
