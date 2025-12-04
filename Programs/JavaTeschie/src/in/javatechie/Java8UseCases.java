package in.javatechie;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Java8UseCases {

	public static void main(String[] args) {
		// frequency of each character
		String input = "ilovejavatechie";
		Map<String, Long> map = Arrays.stream(input.split(""))
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println(map);
		System.out.println("-------------------------------------");
		
	    // duplicate elements in a string
		List<String> duplicateElements = Arrays.stream(input.split(""))
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
				.entrySet().stream()
				.filter(a -> a.getValue() > 1)
				.map(Map.Entry::getKey)
				.collect(Collectors.toList());
		System.out.println(duplicateElements);
		System.out.println("-------------------------------------");
		
		// unique elements in a string
		List<String> uniqueElements = Arrays.stream(input.split(""))
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
				.entrySet().stream()
				.filter(a -> a.getValue() == 1)
				.map(Map.Entry::getKey)
				.collect(Collectors.toList());
		System.out.println(uniqueElements);
		System.out.println("-------------------------------------");
		
		// find first non repeat elements in given string
		String firstNonRepeatElement = Arrays.stream(input.split(""))
				.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new ,Collectors.counting()))
				.entrySet().stream()
				.filter(a -> a.getValue() == 1)
				.findFirst().get().getKey();
		System.out.println("1stNonRepeatElement is "+firstNonRepeatElement);
		System.out.println("-------------------------------------");
		
		// find first repeating element in given string
		String firstRepeatElement = Arrays.stream(input.split(""))
				.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new ,Collectors.counting()))
				.entrySet().stream()
				.filter(a -> a.getValue() > 1)
				.findFirst().get().getKey();
		System.out.println("1stRepeatElement is "+firstRepeatElement);
		System.out.println("-------------------------------------");
		
		// 2nd highest element from the array
		int[] numbers = {5,9,2,11,2,8,21,1};
		Integer integer = Arrays.stream(numbers).boxed()
				.sorted(Comparator.reverseOrder())
				.skip(1)
				.findFirst()
				.get();
		System.out.println(integer);
		System.out.println("-------------------------------------");
		
		// longest string from the given array
		String[] strArray = {"java", "techie", "springboot", "microservices"};
		String longestString = Arrays.stream(strArray)
				.reduce((word1, word2) -> word1.length() > word2.length() ? word1:word2)
				.get();
		System.out.println(longestString);
		System.out.println("-------------------------------------");
		
		// element starts with 1
		List<String> stringList = Arrays.stream(numbers)
				.boxed()
				.map(s-> s + "")
				.filter(s-> s.startsWith("1"))
				.collect(Collectors.toList());
		System.out.println(stringList);
		
		
		
	}

}
