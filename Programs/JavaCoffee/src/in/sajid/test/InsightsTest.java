package in.sajid.test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class InsightsTest {

	public static void main(String[] args) {
		List<String> strings = Arrays.asList("dog","cat","Elephant","rabbit","fox","giraffe","ant","zebra","owl");
		
		Map<Integer, Integer> groupByLength = new HashMap<>();
		
		for(String str:strings) {
			int length = str.length();
			groupByLength.put(length, groupByLength.getOrDefault(length,0)+1);
		}
		for(Map.Entry<Integer, Integer> entry : groupByLength.entrySet()) {
			System.out.println("Strings of length "+entry.getKey()+":"+entry.getValue());
		}
		
		System.out.println("----------------------------------");
		
		Map<Integer, Long> map = strings.stream()
				.collect(Collectors
						.groupingBy(String::length,Collectors.counting()));
		map.forEach((length1, count) -> 
		System.out.println("Strings of length "+length1+":"+count));
		
		System.out.println("----------------------------------");
		
		Map<Integer, Long> map1 = strings.stream()
				.collect(Collectors
						.groupingBy(
								String::length,Collectors.counting()));
		map.forEach((length1, count) ->
		System.out.println("Strings of length "+length1+":"+count));	
	}

}
