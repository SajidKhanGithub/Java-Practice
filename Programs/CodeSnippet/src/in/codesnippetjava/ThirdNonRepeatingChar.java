package in.codesnippetjava;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ThirdNonRepeatingChar {

	public static void main(String[] args) {
		String input = "Sajid Ali Khan";

        // Normalize input: remove spaces and convert to lowercase
        String normalized = input.replaceAll(" ", "").toLowerCase();

        // Step 1: Count character frequencies using LinkedHashMap to preserve order
        LinkedHashMap<Character, Long> freqMap = normalized.chars()  // IntStream: [97, 98, 99]
        		.mapToObj(c -> (char) c) // Stream<Character>: ['a', 'b', 'c']
                .collect(Collectors.groupingBy(
                        Function.identity(), // group by character itself (key)
                        LinkedHashMap::new,  // use LinkedHashMap to preserve order
                        Collectors.counting() // count how many times each char occurs
                ));

        System.out.println("Character Frequencies: " + freqMap);

        // Step 2: Filter non-repeating characters and get the 3rd one
        List<Character> nonRepeatingChars = freqMap.entrySet().stream()
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        System.out.println("Non-repeating characters in order: " + nonRepeatingChars);

        if (nonRepeatingChars.size() >= 3) {
            System.out.println("3rd non-repeating character: " + nonRepeatingChars.get(2));
        } else {
            System.out.println("Less than 3 non-repeating characters found.");
        }
        
//        Optional<Character> first = freqMap.entrySet().stream().map(Map.Entry::getKey).distinct().sorted().skip(2).findFirst();
//        System.out.println(first);

	}

}
