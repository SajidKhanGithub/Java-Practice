package in.codesnippetjava;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindFirstNonRepeatingCharacter {

	public static void main(String[] args) {
		String input = "swiss";
		
		LinkedHashMap<Character,Long> map = input.chars() // IntStream: [97, 98, 99]
					.mapToObj(c -> (char) c) // Stream<Character>: ['a', 'b', 'c']
					.collect(Collectors.groupingBy(
							Function.identity(), // group by character itself (key)
							LinkedHashMap::new, // use LinkedHashMap to preserve order
							Collectors.counting() 
					));
		System.out.println(map);
		
		Optional<Character> findFirst = map.entrySet().stream()
				.filter(key -> key.getValue()==1)
				.map(Map.Entry::getKey)
				.findFirst();
//		System.out.println("First non repeating character is : " + findFirst.get());
		 if (findFirst.isPresent()) {
	            System.out.println("1st non-repeating character: " + findFirst.get());
	        } else {
	            System.out.println("No non-repeating characters found.");
	        }
		
		// Alternative approach
		System.out.println("========================================");
		 String name = "Sajid Ali Khan";

	        // Normalize the input: remove spaces and convert to lowercase
	        String normalized = name.replaceAll(" ", "").toLowerCase();

	        // Count frequency using LinkedHashMap to preserve insertion order
	        LinkedHashMap<Character, Long> frequencyMap = normalized.chars()
	                .mapToObj(c -> (char) c)
	                .collect(Collectors.groupingBy(
	                        Function.identity(),
	                        LinkedHashMap::new,
	                        Collectors.counting()
	                ));

	        System.out.println("Character Frequencies: " + frequencyMap);

	        // Find the first non-repeating character
	        Optional<Character> firstNonRepeating = frequencyMap.entrySet().stream()
	                .filter(entry -> entry.getValue() == 1)
	                .map(Map.Entry::getKey)
	                .findFirst();

	        if (firstNonRepeating.isPresent()) {
	            System.out.println("1st non-repeating character: " + firstNonRepeating.get());
	        } else {
	            System.out.println("No non-repeating characters found.");
	        }
	        
	     // Find the 2nd non-repeating character
	        Optional<Character> secondNonRepeating = frequencyMap.entrySet().stream()
	                .filter(entry -> entry.getValue() == 1)
	                .map(Map.Entry::getKey)
	                .skip(1)
	                .findFirst();

	        if (secondNonRepeating.isPresent()) {
	            System.out.println("1st non-repeating character: " + secondNonRepeating.get());
	        } else {
	            System.out.println("No non-repeating characters found.");
	        }
	}

}
