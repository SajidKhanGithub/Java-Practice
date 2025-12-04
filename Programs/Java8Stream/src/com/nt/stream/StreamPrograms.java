package com.nt.stream;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class StreamPrograms {

	public static void main(String[] args) {
		List<Integer> mylist = Arrays.asList(10,15,8,49,25,98,32,11);
		List<Integer> mylist1= Arrays.asList(2, 3, 5, 7, 11, 13);
		
		//find out all the even numbers exist in the list using Stream functions
		mylist.stream().filter(n -> n%2 == 0).forEach(System.out::println);
		mylist.stream().filter(n -> n%2 == 0).forEach(c ->System.out.println(c));
		// alternative approach
		List<Integer> evennumbers=mylist.stream()
				.filter(n-> n%2 == 0)
				.collect(Collectors.toList());
		System.out.println("Even numbers are: "+evennumbers);
		
		//find out all the numbers starting with 1 using Stream functions
		List<String> start=mylist.stream()
				.map(s->s +"") // Convert integer to String
				.filter(s->s.startsWith("1"))
				.collect(Collectors.toList());
		System.out.println("Numbers that starts with 1 are: "+start);
		
		//find the first element of the list using Stream functions
		mylist.stream().findFirst().ifPresent(x -> System.out.println(x));
		// alternative approach
		mylist.stream().findFirst().ifPresent(System.out::println);
		// alternative approach
		int firstElement=mylist.stream().findFirst().get();
		System.out.println("First Element in the list is: "+firstElement);
		//find the last element of the list using Stream functions
		Integer lastElement = mylist.stream().reduce((s1, s2) -> s2).get();
		System.out.println("Last Element in the list is: "+lastElement);
		System.out.println();
		//A simple example find the first element from List based upon condition.
		//here the 2nd list is sorted

		int primeGreaterThanFive = mylist1.stream()
				.peek(num -> System.out.println("will filter " + num)) 
				.filter(x -> x > 5) 
				.findFirst() 
				.get(); 
		System.out.println("primeGreaterThanFive");
		
		 List<Integer> primeGreaterThanFiveAre = mylist1.stream()
//				.peek(num -> System.out.println("will filter " + num)) 
				.filter(x -> x > 5)  
				.collect(Collectors.toList());
		System.out.println("Prime numbers which are greater than 5 are: "+primeGreaterThanFiveAre);
		//sorting the list
		List<Integer> sortedList= mylist.stream()
         .sorted().collect(Collectors.toList());
		System.out.println("After sorting list: "+sortedList);
		
		//sorting the list in reverse order
		mylist.stream().sorted(Collections.reverseOrder())
        .forEach(System.out::println);
		
	}

}
