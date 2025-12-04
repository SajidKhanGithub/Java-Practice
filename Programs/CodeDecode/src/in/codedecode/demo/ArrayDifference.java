package in.codedecode.demo;

import java.util.Arrays;
import java.util.stream.IntStream;

public class ArrayDifference {
	
	 public static void main(String[] args) {
	        int[] arr = {10, 7, 5, 3, 2};
	        int[] result = computeDifferences(arr);
	        System.out.println("Final Result: " + result[0]);
	    }

	    public static int[] computeDifferences(int[] currentArr) {
	        // Base case: if array has only 1 element, return it
	        if (currentArr.length == 1) {
	            return currentArr;
	        }
	        
	        // Compute the new array of differences
	        int[] newArr = IntStream.range(0, currentArr.length - 1)
	                .map(i -> Math.abs(currentArr[i] - currentArr[i + 1]))
	                .toArray();
	        
	        System.out.println(Arrays.toString(newArr));
	        
	        // Recursive call with the new array
	        return computeDifferences(newArr);
	    }

}

// Alternative approach
/*
import java.util.Arrays;
import java.util.stream.IntStream;

public class ArrayDifference {

    public static void main(String[] args) {
        int[] arr = {10, 7, 5, 3, 2};
        int result = computeDifference(arr);
        System.out.println("Final Result: " + result);
    }

    public static int computeDifference(int[] arr) {
        while (arr.length > 1) {
            arr = IntStream.range(0, arr.length - 1)
                    .map(i -> Math.abs(arr[i] - arr[i + 1]))
                    .toArray();
            System.out.println(Arrays.toString(arr));
        }
        return arr[0]; // Only one element left
    }
}
*/

