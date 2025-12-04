package com.nt.user;

import java.util.Arrays;

public class CompareArrays {

	public static void main(String[] args) {
		// array size & elements are same irrespective of order then the two arrays are
		// same
		int arr1[] = { 3, 2, 5, 7 };
		int arr2[] = { 2, 3, 7, 5 };

		if (isArrayEquals(arr1, arr2)) {
			System.out.println("The arrays are equal");
		} else {
			System.out.println("The arrays are not equal");
		}

	}

	public static boolean isArrayEquals(int arr1[], int arr2[]) {
		int n = arr1.length;
		int m = arr2.length;

		// checking array size is equals or not
		if (n != m) {
			return false;
		}

		// sort the arrays
		Arrays.sort(arr1);
		Arrays.sort(arr2);

		for (int i = 0; i < n; i++) {
			if (arr1[i] != arr2[i]) {
				return false;
			}
		}
		return true;

	}

}
