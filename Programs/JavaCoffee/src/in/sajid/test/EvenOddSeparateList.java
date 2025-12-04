package in.sajid.test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EvenOddSeparateList {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
		Map<Boolean, List<Integer>> map = numbers.stream()
		.collect(Collectors.partitioningBy(n -> n % 2 ==0));
		System.out.println(map);
		
		
				

	}

}
