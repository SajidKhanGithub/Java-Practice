package in.codesnippetjava;

import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostFrequentChar {

	public static void main(String[] args) {
		String input = "success";
		 Map<Character, Long> map = input.chars().mapToObj(c -> (char) c)
			.collect(Collectors.groupingBy(
					Function.identity(),
					Collectors.counting()
					));
		 Optional<Entry<Character,Long>> max = map.entrySet().stream()
		 .max(Map.Entry.comparingByValue());
		 System.out.println(map);
		 System.out.println(max);

	}

}
