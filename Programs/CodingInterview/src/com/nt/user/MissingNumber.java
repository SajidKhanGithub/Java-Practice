package com.nt.user;

public class MissingNumber {

	public static void main(String[] args) {
		//out of the natural numbers from 1 to 10 one number is missing. find the missing number
		int arr[] = { 1, 2, 3, 4, 6, 7, 8, 9, 10 };
		
		int sum = (10 * 11) / 2; //(n * n+1) / 2
	//	System.out.println(sum);
		int actualsum = 0;
		for(int i = 0; i < arr.length; i++) {
			actualsum = actualsum + arr[i];
		}
		System.out.println("Missing number is :"+(sum - actualsum));
	}

}
