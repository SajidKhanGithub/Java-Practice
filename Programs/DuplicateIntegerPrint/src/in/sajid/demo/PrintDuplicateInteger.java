package in.sajid.demo;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class PrintDuplicateInteger {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList(1, 2, 3, 4, 1, 2, 3, 5, 8, 7, 5, 9);
		
		Set<Integer> duplicates = list.stream().filter(i -> Collections.frequency(list, i) > 1)
				.collect(Collectors.toSet());
		System.out.println(duplicates + " " + duplicates.size());

		Set<Integer> set = new HashSet<Integer>();
		Set<Integer> duplicateSet = list.stream().filter(n -> !set.add(n)).collect(Collectors.toSet());
		duplicateSet.forEach(System.out::println);
		
		/**
		 * 
		 * @author  pratik sinha
		 *
		 */
		
//			  int a[] = { 1, 4, 5, 2, 12, 34, 2, 11 };
//			  System.out.println("Duplicate number by java 1.8 : " + findDuplicateNumberByJava1_8(a));
//		
//		 public static int findDuplicateNumberByJava1_8(int[] a) {
//		  Map<Integer, Long> map = Arrays.stream(a).boxed()
//		    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//		  int duplicate = map.keySet().stream().filter(x -> map.get(x) > 1).findFirst().orElse(0);
//		  // If there have more then one duplicate then used this
//		 map.keySet().stream().filter(x -> map.get(x) > 1).forEach(System.out::println);
//		  return duplicate;
//		 }

		List<Integer> duplicate1 = list.stream()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
				.filter(p -> p.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());
		System.out.println(duplicate1);

		Set<Integer> duplicate11 = list.stream()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
				.filter(p -> p.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toSet());
		System.out.println(duplicate11);

		// Using Collectors.toMap() and Math::addExact for counting duplicates
		Map<Integer, Integer> duplicateCountMap = list.stream()
				.collect(Collectors.toMap(Function.identity(), i -> 1, Math::addExact));
	
		// 2.1 print unique elements
		System.out.println("\n Unique elements in Integer[] array : \n");
		duplicateCountMap.entrySet().stream().forEach(entry -> System.out.println(entry.getKey()));
		
		// 2.2 print duplicate elements
		System.out.println("\n Duplicate elements in String[] array : \n");
		duplicateCountMap.entrySet().stream().filter(entry -> entry.getValue() > 1)
				.forEach(entry -> System.out.println(entry.getKey()));

		// 2.3 print Map with duplicate count
		System.out.println("\n Map Key as Company and Value as its duplicate count : \n");
		duplicateCountMap.forEach((key, value) -> System.out.println("Key : " + key + "\t Count : " + value));
	}

}
