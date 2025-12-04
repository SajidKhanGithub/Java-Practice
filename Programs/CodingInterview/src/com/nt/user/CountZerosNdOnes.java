package com.nt.user;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountZerosNdOnes {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(0, 1, 1, 0, 1, 0, 1, 1, 1, 0);
		Integer sum = numbers.stream().reduce(0, Integer::sum);

		System.out.println("Number of 1s are: " + sum);
		System.out.println("Number of 0s are: " + (numbers.size() - sum));

		// Java count occurrence of each element in an integer array
		int[] arr = { 1, 6, 2, 8, 5, 4, 7, 7, 5, 7 };
		Arrays.stream(arr).collect(ArrayList::new, ArrayList::add, ArrayList::addAll).stream()
				.collect(Collectors.groupingBy(s -> s)).forEach((k, v) -> System.out.println(k + " " + v.size()));
		System.out.println("------------------------");
		
		Arrays.stream(arr).boxed().collect(Collectors.groupingBy(s -> s))
				.forEach((k, v) -> System.out.println(k + " " + v.size()));
		System.out.println("------------------------");
		/*
		 * Map<Integer,Integer> occurrences = Arrays.stream(arr) .boxed()
		 * .collect(Collectors.groupingBy(s -> s, Collectors.counting()));
		 */

		List<Integer> numsList = Arrays.asList(1, 2, 3, 5, 2, 4, 3, 1, 2, 2, 4, 4, 5);
		Map<Integer, Long> map = numsList.stream()
				.collect(Collectors.groupingBy(Integer::intValue, Collectors.counting()));
		map.forEach((key, value) -> {
			System.out.println(key + " = " + value);
		});
		System.out.println("------------------------");

//		int[] arr = {1, 6, 2, 8, 5, 4, 7, 7, 5, 7};
		/*
		 * Map<Integer, Long> counts = Arrays.stream(arr) .boxed()
		 * .collect(collectingAndThen(groupingBy(n -> n, counting()), map ->
		 * map.entrySet().stream() .filter(n -> n.getValue() > 1)
		 * .collect(toMap(Entry::getKey, Entry::getValue)) ));
		 * System.out.println(counts.toString());
		 * System.out.println("------------------------");
		 */

		/*
		 * Map<Object, Long> counts1 = Arrays.stream(arr) .collect(ArrayList::new,
		 * ArrayList::add, ArrayList::addAll) .stream()
		 * .collect(groupingBy(Function.identity(), counting()));
		 * counts.values().removeIf(count -> count < 2); .collect(groupingBy(
		 * Function.identity(), HashMap::new, counting()));
		 * System.out.println(counts1.toString());
		 * System.out.println("------------------------");
		 */
	}

}
