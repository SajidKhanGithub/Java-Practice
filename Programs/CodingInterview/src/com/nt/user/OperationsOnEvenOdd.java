package com.nt.user;

public class OperationsOnEvenOdd {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5, 6 };
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				System.out.println(arr[i] + 1);
			} else if (arr[i] % 5 == 0) {
				System.out.println(arr[i] + 5);
			} else if (arr[i] % 2 != 0) {
				System.out.println(arr[i] + 3);
			}
		}

	}

}
