package in.codedecode.demo;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class DuplicateCharInString {

	public static void main(String[] args) {
		
		System.out.println(findDuplicatesUsingMap("code decode"));

	}

	private static Set<Character> findDuplicatesUsingMap(String name) {
		
		Set<Character> duplicates = new LinkedHashSet<>();
		
		HashMap<Character, Integer> countMap = new HashMap<Character, Integer>();
		
		for(int i = 0; i < name.length(); i++) {
			
			if(countMap.containsKey(name.charAt(i))) {
				countMap.put(name.charAt(i), countMap.get(name.charAt(i)) + 1);
				
			} else {
				countMap.put(name.charAt(i), 1); // 1st C is stored and value is 1
			}
		}
		
		for(Map.Entry<Character, Integer> entry : countMap.entrySet()) { // map contains entry object. Each map has an entrySet
			// an entrySet return an Entry which is the inner class of Map, which is carrying your <key,value> pair
			if(entry.getValue() > 1) {
				duplicates.add(entry.getKey());
			}
		}
		return duplicates;
		
	}

}
