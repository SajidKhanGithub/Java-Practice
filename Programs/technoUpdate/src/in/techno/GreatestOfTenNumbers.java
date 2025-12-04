package in.techno;

import java.util.Scanner;

public class GreatestOfTenNumbers {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		// Input ten numbers
		int[] numbers = new int[10];
		for (int i = 0; i < 10; i++) {
			System.out.print("Enter number " + (i + 1) + ": ");
			numbers[i] = scanner.nextInt();
		}

		// Find the greatest number
		int greatestNumber = findGreatestNumber(numbers);

		// Display the result
		System.out.println("The greatest number among the entered numbers is: " + greatestNumber);

		scanner.close();
	}

	public static int findGreatestNumber(int[] numbers) {
		// Initialize max to the first element of the array
		int max = numbers[0];

		// Iterate through the array to find the maximum element
		for (int i = 1; i < numbers.length; i++) {
			if (numbers[i] > max) {
				max = numbers[i];
			}
		}

		return max;

	}

}
