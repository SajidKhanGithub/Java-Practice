package com.nt.user;

public class StringMidUpperLower {

	public static void main(String[] args) {
		// a string is given. print half of the part in lower case & other half in upper
		// case
		String str = "Hello World Hello World";
		int mid = str.length() / 2;

		String lowerCase = "";
		String upperCase = "";

		for (int i = 0; i < str.length(); i++) {
			if (i < mid) {
				lowerCase = lowerCase + Character.toLowerCase(str.charAt(i));
			} else {
				upperCase = upperCase + Character.toUpperCase(str.charAt(i));
			}
		}
		System.out.println(lowerCase + upperCase);

	}

}
