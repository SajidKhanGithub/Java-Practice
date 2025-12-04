package in.sajid.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Operations {

	public static void main(String[] args) {
		List<String> nameList = new ArrayList<String>();
		nameList.add("Sajid");
		nameList.add("Saroj");
		nameList.add("Sajid");
		nameList.add("Ashok");
		nameList.add("Rahul");
		nameList.add("Ranjan");
		nameList.add("Achanak");
		
		// print distinct names
		List<String> distinctList = nameList.stream().distinct().collect(Collectors.toList());
		System.out.println(distinctList);
		System.out.println("Distinct names are ::"+distinctList);
		System.out.println();
		
		// select first n names from a list of names
		List<String> firstNElementsList = nameList.stream().limit(3).collect(Collectors.toList());
		System.out.println("first n names are ::"+firstNElementsList);
		System.out.println();
		
		// skip first n names from the list
		List<String> skipNElementsList = nameList.stream().skip(3).collect(Collectors.toList());
		System.out.println("first n names are ::"+skipNElementsList);
		System.out.println();
		
		// find length of each names from a list of names
		Map<String,Integer> map = nameList.stream().distinct().collect(Collectors.toMap(Function.identity(), String::length));
		System.out.println("Length of each names::");
		System.out.println(map);
		System.out.println();
		
		// print unique names
//		nameList.stream().distinct().collect(Collectors.toList()).forEach(c -> System.out.println(c));
		
		// sort according to natural order
		System.out.println("sorting according to natural order"); 
		nameList.stream().sorted().collect(Collectors.toSet()).forEach(System.out::println);
		System.out.println();
		
		// sort according to their length
		System.out.println("sorting according to natural order::"); 
		nameList.stream().sorted(Comparator.comparingInt(String::length)).collect(Collectors.toList())
		.forEach(System.out::println);
		System.out.println();
		
		// store first 3 names in a mutable container
		 List<String> mutableContainer = new ArrayList<>(nameList.subList(0, 3));

	        System.out.println("Elements in the mutable container:: ");
	        for (String name : mutableContainer) {
	            System.out.println(name);
	        }
//	        for (int i = 0; i < mutableContainer.size(); i++) {
//	            String name = mutableContainer.get(i);
//	            System.out.println(name);
//	        }
	        System.out.println();
	        
	    // names whose length is equal to 5 from a list using anymatch() and print a message    
	    boolean hasLongNames = nameList.stream().anyMatch(e ->e.length() == 5);
	    if (hasLongNames) {
            System.out.println("There are names in the list with a length is equal to 5.");
        } else {
            System.out.println("No names in the list have a length is equal to 5.");
        }
	    System.out.println();
	    
	 // names whose length is greater than 5 from a list using allmatch() and print a message    
	    boolean hasLongNames1 = nameList.stream().allMatch(e -> e.length() > 5);
	    if (hasLongNames1) {
            System.out.println("There are names in the list with a length is greater than 5.");
        } else {
            System.out.println("No names in the list have a length is greater than 5.");
        }
	    System.out.println();
	    
	    // find first name in the nameList
	    Optional<String> findFirst = nameList.stream().findFirst();
	    String first = findFirst.get();
	    System.out.println("First name is:: "+first);
	    System.out.println();
	    
	    // first three names from the list
	    List<String> firstThreeNames = nameList.subList(0, Math.min(nameList.size(), 3));
        System.out.println("The first three names from the list are:");
        for (String name : firstThreeNames) {
            System.out.println(name);
        }
        System.out.println();
        
        // java program to sort names in an alphabetical order from a given list
        Collections.sort(nameList);
        System.out.println("Names in alphabetical order:");
        for (String name : nameList) {
            System.out.println(name);
        }
        int[] a = {10,20,30,40,50};
        int sum = IntStream.of(a).sum();
        System.out.println("The sum is " + sum);
        
        int [] arr = {1,2,3,4};
        int sum1 = Arrays.stream(arr).sum();
        System.out.println(sum1);
	}

}
