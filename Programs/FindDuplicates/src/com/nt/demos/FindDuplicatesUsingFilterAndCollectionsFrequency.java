/* Using Stream.filter() and Collections.frequency() methods
 * 
 * 
->Convert Original list into Set using collect(Collectors.toSet()) method which results into new Set with unique elements
->For finding duplicates, use Stream.filter() method by checking whether Collections.frequency() method returns value greater than 1 or not
->If it is greater than 1, then it means that there are duplicates present in the Original List
->Finally, store those elements into another new Set using collect(Collectors.toSet()) method*/


package com.nt.demos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDuplicatesUsingFilterAndCollectionsFrequency {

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
        
        // 2. get unique elements after removing duplicates
        Set<String> distinctCompanies = companies.stream().collect(Collectors.toSet());
        
        // 2.1 print unique elements
        System.out.println("\n2. Unique elements : \n");
        distinctCompanies.forEach(System.out::println);
        
        // 3. get duplicate elements
        Set<String> duplicateCompanies= companies.stream().filter(company -> Collections.frequency(companies, company) > 1)
        .collect(Collectors.toSet());
        
     // 3.1 print duplicate elements
        System.out.println("\n3. Duplicate elements : \n");
        duplicateCompanies.forEach(System.out::println);

	}

}
