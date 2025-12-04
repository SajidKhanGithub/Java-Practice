package in.sajid.test;

import java.util.Arrays;

public class ComparingArrays {

	public static boolean isArraysEqual(int arr1[], int arr2[]) {
		int x = arr1.length;
		int y = arr2.length;
		
		// checking array size equal or not
		if(x != y) {
			return false;
		}
		// sort arrays
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		
		for(int i=0; i<x; i++) {
			if(arr1[i] != arr2[i]) {
				return false;
			}
		}
		return true;
		
	}
	public static void main(String[] args) {
		int arr1[] = { 3, 2, 5, 7 };
		int arr2[] = { 2, 3, 7, 5 };
		
		if(isArraysEqual(arr1, arr2)) {
			System.out.println("Arrays are equal");
		} 
		else {
			System.out.println("Arrays are not equal");
		}
	}

}
