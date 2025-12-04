package in.codedecode.demo;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class StartsWithTricky {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10,15,18,49,null,23);
		
		List<Integer> collect = list.stream()
		.filter(i -> Objects.nonNull(i))
		.filter(i -> i.toString().startsWith("1"))
		.collect(Collectors.toList());
		System.out.println(collect);
	}

}
