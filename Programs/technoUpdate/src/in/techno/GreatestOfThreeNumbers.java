package in.techno;

import java.util.Scanner;

public class GreatestOfThreeNumbers {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);

        // Input three numbers
        System.out.print("Enter the first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter the second number: ");
        int num2 = scanner.nextInt();

        System.out.print("Enter the third number: ");
        int num3 = scanner.nextInt();

        // Find the greatest number
        int greatestNumber = findGreatestNumber(num1, num2, num3);

        // Display the result
        System.out.println("The greatest number among " + num1 + ", " + num2 + ", and " + num3 + " is: " + greatestNumber);

        scanner.close();
    }

    public static int findGreatestNumber(int a, int b, int c) {
        // Using ternary operator to find the maximum of three numbers
        int max = (a > b) ? (a > c ? a : c) : (b > c ? b : c);
        return max;
    	
    }

}
