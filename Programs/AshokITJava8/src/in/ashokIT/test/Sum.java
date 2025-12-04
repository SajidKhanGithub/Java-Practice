package in.ashokIT.test;

import java.util.Arrays;

public class Sum {

	public static void main(String[] args) {
		int[] nums = { 1, 2, 3, 4, 5 };

		/*
		 * int sum = 0; for(int i : nums) { sum = sum + i; } System.out.println(sum);
		 */

		int reduce = Arrays.stream(nums).reduce(0, (a, b) -> a + b);
		System.out.println(reduce);

		  int sum = 0; 
		  for(int i = 0; i <= nums.length; i++) { 
			  sum = sum + i; 
		  }
		  System.out.println("sum: "+sum);
		 
		 

	}

}
