package in.codedecode.demo;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Demo {
	
	public static void fetchSecondSmallestElement(int[] arr) {
		int SecondSmallestElement = Arrays.stream(arr).sorted().skip(1).findFirst()
		.orElseThrow(()-> new IllegalArgumentException("Array doesn't have 2nd highest element"));
		System.out.println("Second Smallest Element is: "+SecondSmallestElement);
	}
	
	public static void fetchSecondHighestElement(int[] arr) {
		int SecondHighestElement = Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst()
		.orElseThrow(()-> new IllegalArgumentException("Array doesn't have 2nd highest element"));
		System.out.println("Second Highest Element is: "+SecondHighestElement);
	}
	
/*	public static void fetchCommonElements(int[] arr1, int[] arr2) {
		List<Integer> commonElement = Arrays.stream(arr1)
				.filter(number -> Arrays.stream(arr2).anyMatch(arr2Number -> arr2Number == number))
				.boxed().collect(Collectors.toList());
		System.out.println("Common elements are: "+commonElement);
	}*/
	// best approach
	public static void fetchCommonElements(int[] arr1, int[] arr2) {
	    // Convert arr2 to a HashSet for fast lookup (O(1) time complexity)
	    Set<Integer> set2 = Arrays.stream(arr2)
	                              .boxed()
	                              .collect(Collectors.toSet());

	    // Filter elements in arr1 that are present in set2 (common elements)
	    List<Integer> commonElement = Arrays.stream(arr1)
	    									.filter(num -> set2.contains(num))
	                                        .boxed()
	                                        .collect(Collectors.toList());

	    System.out.println("Common elements are: " + commonElement);
	}

	
	public static void reverseGivenArrayInPlace(int[] arr) {
		IntStream.range(0, arr.length / 2)
		.forEach(i -> {
			int temp = arr[i];
			arr[i] = arr[arr.length - i - 1];
			arr[arr.length - i - 1] = temp;
		});
		System.out.println("Reversed array is: " + Arrays.toString(arr));
	}
	
	public static void fetchLengthOfLongestString(String[] strings) {
		int maxLength = Arrays.stream(strings).mapToInt(string -> string.length()).max().orElse(0);
		System.out.println("Longest string length is: "+maxLength);
	}

	public static void main(String[] args) {
		// given an array of integers, write a java8 program to find the 2nd smallest element
		
		int[] numbers = {5, 2, 8, 3, 1};
		
		fetchSecondSmallestElement(numbers);
		fetchSecondHighestElement(numbers);
		System.out.println("----------------------------------------------------------");
		
		// given 2 array of integers, write a java8 program to find the common elements
		
		int[] array1 = {1, 2, 3, 4, 5};
		int[] array2 = {4, 5, 6, 7, 8};
		
		fetchCommonElements(array1, array2);
		System.out.println("----------------------------------------------------------");
		
		// write a java8 program to reverse an array of integers in-place
		int[] arr3 = {1, 2, 3, 4, 5};
		int[] arr = {3, 5, 1, 4, 2, 7};
		reverseGivenArrayInPlace(arr);
		System.out.println("----------------------------------------------------------");
		
		// given 2 array of strings, write a java8 program to find the length of the longest string
		String[] strings = {"Apple", "Banana", "Avocado", "Apricot", "Grapes"};
		fetchLengthOfLongestString(strings);
	}

}
