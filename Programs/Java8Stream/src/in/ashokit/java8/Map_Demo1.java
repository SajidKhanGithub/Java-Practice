package in.ashokit.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Map_Demo1 {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("india","usa","uk", "japan");
		
		names.stream().map(name -> name.toUpperCase()).forEach(System.out::println);
		System.out.println();
		names.stream().map(name -> name.toUpperCase()).forEach(n -> System.out.println(n));
		System.out.println();
		List<String> list = names.stream().map(String::toUpperCase).collect(Collectors.toList());
		System.out.println(list);

	}

}
