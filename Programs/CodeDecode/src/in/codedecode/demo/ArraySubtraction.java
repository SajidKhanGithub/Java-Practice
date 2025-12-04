package in.codedecode.demo;

import java.util.Arrays;
import java.util.stream.IntStream;

public class ArraySubtraction {
	
	 public static void main(String[] args) {
		 int[] arr = {10, 7, 5, 3, 2};

		 while (arr.length > 1) {
	            final int[] currentArr = arr;  

	            int[] newArr = IntStream.range(0, currentArr.length - 1)
	                .map(i -> Math.abs(currentArr[i] - currentArr[i + 1]))
	                .toArray();

	            arr = newArr;
	            System.out.println(Arrays.toString(arr));
	        }

	        System.out.println("Final Result: " + arr[0]);
	}
}


