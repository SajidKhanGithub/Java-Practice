package in.codesnippetjava;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SecondMostFrequentWord {

	public static void main(String[] args) {
		
		List<String> words = Arrays.asList("apple", "banana","orange", "apple","orange","banana", "apple", "grape",
				"apple", "orange", "banana", "orange");
		
		Map<String, Long> map = words.stream().
				collect(Collectors
						.groupingBy(
								Function.identity(), Collectors.counting()));
		System.out.println(map);
		
		Optional<Entry<String,Long>> findFirst = map
				.entrySet().stream()
				.sorted(Map.Entry.<String,Long>comparingByValue()
						.reversed())
				.skip(1)
				.findFirst();
		System.out.println(findFirst);

	}

}
