/* Using Stream.filter() and Set.add() methods
 
->Create HashSet object to store/add unique elements
->For finding duplicates,
   ->use Stream.filter() method by adding elements into newly created HashSet object
   ->if it returns false then it means that there are duplicates present in the Original List
   ->finally, store those elements into another new Set using collect(Collectors.toSet()) method
->By doing this,
   ->newly created HashSet object will contain only unique elements
   ->filtered stream contains duplicate elements in another Set */

package com.nt.demos;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDuplicatesUsingFilterAndSetAddMethod {

	public static void main(String[] args) {
		
		// 1. list of Strings
        List<String> companies = new ArrayList<String>();
 
 
        // 1.1 add string elements to List
        companies.add("Meta");
        companies.add("Apple");
        companies.add("Amazon");
        companies.add("Netflix");
        companies.add("Meta"); // duplicate
        companies.add("Google");
        companies.add("Apple"); // duplicate
 
 
        // 1.2 print original List to console
        System.out.println("1. Original List with duplicates : \n");
        companies.forEach(System.out::println);
 
 
        // 2. create Set object to store unique elements
        Set<String> distinctCompanies = new HashSet<>();
 
 
        // 3. get duplicate elements
		 Set<String> duplicateCompanies =companies.stream()
		.filter(company -> !distinctCompanies.add(company))
		.collect(Collectors.toSet());
		 
		// 2.1 print unique elements
	    System.out.println("\n2. Unique elements : \n");
	    distinctCompanies.forEach(System.out::println);f
	        
	 // 3.1 print duplicate elements
        System.out.println("\n3. Duplicate elements : \n");
        duplicateCompanies.forEach(System.out::println);
	        

	}

}
