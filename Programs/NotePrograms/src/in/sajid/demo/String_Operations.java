package in.sajid.demo;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class String_Operations {

	public static void main(String[] args) {
		String[] text = {"hello", "bye"};

		int[] lengths = Arrays.stream(text)
		    .mapToInt(String::length)
		    .toArray();
		System.out.println(Arrays.toString(lengths));
		
		String[] text1 = {"hello", "bye", "morning", "sunny"};
		List<String> asList = Arrays.asList(text1);
		int max = asList.stream().map(String::length).max(Integer::compareTo).get();
		System.out.println(max);
	}

}
