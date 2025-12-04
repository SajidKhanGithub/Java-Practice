package in.ashokit.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Stream_Demo1 {

	public static void main(String[] args) {
		
		List<Integer> num = Arrays.asList(66, 32, 45, 12, 20);
		// Approach - 1		
		num.stream().filter(i -> i > 20).forEach(i -> System.out.println(i));
		
		// Approach - 2
		List<Integer> list = num.stream().filter(i -> i > 20).collect(Collectors.toList());
		System.out.println(list);
		System.out.println("-----------------------");

		List<String> names = Arrays.asList("John", "Anushka", "Anupama", "Smith", "Ashok");
		// Approach - 1
		names.stream().filter(i -> i.startsWith("A")).forEach(i -> System.out.println(i));
		// Approach - 2
		List<String> namesList = names.stream().filter(i -> i.startsWith("A")).collect(Collectors.toList());
		System.out.println(namesList);
	}

}
