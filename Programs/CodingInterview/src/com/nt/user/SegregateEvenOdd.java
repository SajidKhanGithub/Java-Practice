package com.nt.user;

public class SegregateEvenOdd {

	public static void main(String[] args) {
		// o/p - {2, 4, 8, 20, 1, 5, 7, 11}
		int arr1[] = { 1, 2, 5, 4, 7, 8, 11, 20 };
		arrayEvenOdd(arr1);
	}

	public static void arrayEvenOdd(int arr[]) {
		int[] a = new int[arr.length];
		int index = 0;

		// add all even elements to resultant array
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				a[index] = arr[i];
				index++;
			}
		}
		// add all odd elements to resultant array
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 != 0) {
				a[index] = arr[i];
				index++;
			}
		}
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i] + ", ");
		}

	}

}
