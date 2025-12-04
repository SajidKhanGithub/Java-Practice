package in.codedecode.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ArrayDifferenceCollection {

	public static void main(String[] args) {

		List<Integer> list = new ArrayList<>(Arrays.asList(10, 7, 5, 3, 2));
	
			while (list.size() > 1) {
				final List<Integer> currentList = list; // Create final reference
				list = IntStream.range(0, currentList.size() - 1)
						.mapToObj(i -> Math.abs(currentList.get(i) - currentList.get(i + 1)))
						.collect(Collectors.toList());
				System.out.println(list);
		}
	}
}
