package com.nt.stream;

import java.util.ArrayList;
import java.util.List;

public class MinMaxUsingStreamMethod {

	public static void main(String[] args) {
		List<Integer> numbers = new ArrayList<>();
		numbers.add(14);
		numbers.add(4);
		numbers.add(11);
		numbers.add(78);
		numbers.add(2);
		numbers.add(99);
		numbers.add(7);
		System.out.println(numbers);
		
		Integer minimum =numbers.stream().min((s1, s2)->s1.compareTo(s2)).get();
		System.out.println("Minimum number inside list is: "+minimum);
		Integer maximum =numbers.stream().max((s1,s2)->s1.compareTo(s2)).get();
		System.out.println("Maximum number inside list is: "+maximum);
	}

}
