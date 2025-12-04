package in.sajid.test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ListToMap {

	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "cherry");
		Map<String, Integer> wordLengthMap = words.stream()
				.collect(Collectors
						.toMap(
								word -> word, 
								String::length
								)
						);
		System.out.println("Word Length Map: " + wordLengthMap);

	}

}
