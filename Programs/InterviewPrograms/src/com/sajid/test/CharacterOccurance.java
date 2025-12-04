package com.sajid.test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CharacterOccurance {

	public static void main(String[] args) {
		String input = "hello world";
		
		Map<Character, Integer> map = new HashMap<>();
		char[] chars = input.toCharArray();
		
		for(char ch : chars) {
			if(!map.containsKey(ch)) {
				map.put(ch, 1);
//				System.out.println(ch);
			}else {
				int value = map.get(ch);
				map.put(ch, value+1);
//				System.out.println(ch);
			}
		}
		System.out.println(map);
	} 
	
/*	public static void main(String[] args) {
        String input = "Hello, World!";
        Map<Character, Integer> characterOccurrenceMap = calculateCharacterOccurrence(input);
        
        System.out.println("Character Occurrence:");
        for (Map.Entry<Character, Integer> entry : characterOccurrenceMap.entrySet()) {
            System.out.println("'" + entry.getKey() + "': " + entry.getValue());
        }
    }
    
    public static Map<Character, Integer> calculateCharacterOccurrence(String input) {
        Map<Character, Integer> characterOccurrenceMap = new HashMap<>();
        
        input.chars()
        .mapToObj(c -> (char) c)
        .forEach(c -> characterOccurrenceMap.put(c, characterOccurrenceMap.getOrDefault(c, 0) + 1));
   
   return characterOccurrenceMap;
} */
	
	/* 	public static void main(String[] args) {
        String input = "Hello, world!";
        
        Map<Character, Long> charOccurrences = calculateCharacterOccurrences(input);
        
        charOccurrences.forEach((character, occurrence) ->
            System.out.println(character + ": " + occurrence)
        );
    }
    
    public static Map<Character, Long> calculateCharacterOccurrences(String input) {
        return input.chars()
            .mapToObj(c -> (char) c)
            .collect(Collectors.groupingBy(
                c -> c,
                Collectors.counting()
            ));
    } */
    
/*    List<Character> chars=Arrays.asList('h','e','l','l','o','w','o','r','l','d');
    Map<Character,Long> map=chars.stream().map(c->c).
    collect(Collectors.groupingBy(c->c,Collectors.counting()));
    System.out.println(map); */

}
