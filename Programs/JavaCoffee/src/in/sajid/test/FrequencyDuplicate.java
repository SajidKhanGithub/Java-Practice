package in.sajid.test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FrequencyDuplicate {

	public static void main(String[] args) {
		
		Integer[] array = {1, 2, 3, 4, 2, 5, 6, 3, 7, 8, 4};
		List<Integer> list = Arrays.asList(array);
		Map<Integer, Long> frequencyMap = 
				list.stream().collect(
						Collectors.groupingBy(
								i -> i, // group by each element
								Collectors.counting()));
		System.out.println("Frequency of numbers are:");
		System.out.println(frequencyMap);
		
		List<Integer> duplicates = frequencyMap.entrySet().stream()
		.filter(entry -> entry.getValue() > 1)
		.map(Map.Entry::getKey)
		.collect(Collectors.toList());
		System.out.println("Duplicates in the array: " + duplicates);
	}

}
