package in.codedecode.demo;

import java.util.Arrays;
import java.util.stream.IntStream;

public class ArrayDifferenceDynamicArray {
	public static void main(String[] args) {
        int[] arr = {10, 7, 5, 3, 2};
        
        for (int size = arr.length; size > 1; size--) {
            final int[] currentArr = arr;  // Create final copy
            arr = IntStream.range(0, size - 1)
                    .map(i -> Math.abs(currentArr[i] - currentArr[i + 1]))
                    .toArray();
            System.out.println(Arrays.toString(arr));
        }
        
        System.out.println("Final Result: " + arr[0]);
    }
}
