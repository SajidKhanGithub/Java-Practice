package in.codedecode.demo;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DemoPractice {
	
	public static void fetchSecondSmallest(int[] arr) {
		int i = Arrays.stream(arr).sorted().skip(1).findFirst()
				.orElseThrow(() -> new IllegalArgumentException("no 2nd smallest number"));
		System.out.println("Second smallest number is: "+i);
		
	}
	
	public static void fetchSecondHighest(int[] arr) {
		int z = Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst()
		        .orElseThrow(() -> new IllegalArgumentException("no 2nd highest number"));
		System.out.println("Second highest number is: "+z);
	}
	
	/*
	 * public static void fetchCommonElemets(int[] arr1, int[] arr2) { List<Integer>
	 * commonElements = Arrays.stream(arr1).filter(arr1Num ->
	 * Arrays.stream(arr2).anyMatch(arr2Num -> arr2Num == arr1Num))
	 * .boxed().collect(Collectors.toList());
	 * System.out.println("Common elements are: "+commonElements); }
	 */
	public static void fetchCommonElemets(int[] arr1, int[] arr2) {
		Set<Integer> set = Arrays.stream(arr2).boxed().collect(Collectors.toSet());
		List<Integer> list = Arrays.stream(arr2)
				.filter(num -> set.contains(num))
				.boxed()
				.collect(Collectors.toList());
		System.out.println("Common elements are: "+list);
	}
	
	public static void reverseGivenArrayInPlace(int[] arr) {
		IntStream.range(0, arr.length/2).forEach(i ->{
			int temp = arr[i];
			arr[i] = arr[arr.length - 1 - i];
			arr[arr.length - 1 - i] = temp;
		}
		);
		System.out.println("Reversed array is: "+Arrays.toString(arr));
	}

	public static void main(String[] args) {
		// given an array of integers, write a java8 program to find the 2nd smallest element
		
				int[] numbers = {5, 2, 8, 3, 1};
//				int[] a = {1, 4, 2, 3, 6, 7, 5, 8};
				fetchSecondSmallest(numbers);
				fetchSecondHighest(numbers);
				System.out.println("----------------------------------------------------------");
				
		// given 2 array of integers, write a java8 program to find the common elements
				
				int[] array1 = {1, 2, 3, 4, 5};
				int[] array2 = {4, 5, 6, 7, 8};	
				
				fetchCommonElemets(array1,array2);
				System.out.println("----------------------------------------------------------");
				
		// write a java8 program to reverse an array of integers in-place
				int[] arr = {1, 2, 3, 4, 5};
				reverseGivenArrayInPlace(arr);
				System.out.println("----------------------------------------------------------");
	}

}
