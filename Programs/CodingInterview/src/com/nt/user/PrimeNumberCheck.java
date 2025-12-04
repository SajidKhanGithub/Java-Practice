package com.nt.user;

public class PrimeNumberCheck {

	public static boolean isPrime(int n) {

		if (n < 2) {
			return false;
		}
		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0) {
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) {
		int n = 11;
		if(isPrime(n)) {
			System.out.println("It is a prime number");
		}else {
			System.out.println("It is not a prime number");
		}

	}

}
