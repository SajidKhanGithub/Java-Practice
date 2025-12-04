package in.telegram;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class NumStartsWith3 {

	public static void main(String[] args) {
		
		int arr[] = {32, 43, 3003, 301, 23};
		
	/*	Stream.of(32, 43, 3003, 301, 23)
		.filter(num -> String.valueOf(num))
		.startsWith("3")
		.forEach(System.out::println); */
		
		for (int num : arr) {
            if (String.valueOf(num).startsWith("3")) {
                System.out.println(num);
            }
        }
		
		System.out.println("-------------------------");
		
		List<Integer> li = Arrays.asList(32, 43, 3003, 301, 23);
		
		li.stream().filter(x -> String.valueOf(x).startsWith("3"))
		.forEach(System.out::println);
		
		System.out.println("-------------------------");
		Arrays.stream(arr).boxed()
		.map(s -> s + "")
		.filter(s -> s.startsWith("3"))
		.forEach(System.out::println);
	}

}
