package com.nt.user;

public class SpecialCharacterCount {

	public static void main(String[] args) {
		String s = "CloudTech1#@!/";
		
		int count = 0;
		String specialCharacterRemoved = ""; //to print alphabets & numbers
		for(int i = 0; i < s.length(); i++) {
			if(!Character.isDigit(s.charAt(i)) && !Character.isLetter(s.charAt(i))
					&& !Character.isWhitespace(s.charAt(i))) {
				count++;
			}
			//else block helps to remove special character
			else {
				specialCharacterRemoved = specialCharacterRemoved + s.charAt(i);				
			}
		}
		if(count == 0) {
			System.out.println("There are no special characters in the string");
		}else {
			System.out.println("Number of Special characters are: "+count);
		}
		System.out.println("After removing special chaeacter: "+ specialCharacterRemoved);

	}

}


/*
 * public class CharacterCount { public static void main(String[] args) { String
 * input = "abc123@#$"; int alphabetCount = 0; int numberCount = 0; int
 * specialCharCount = 0;
 * 
 * StringBuilder alphabets = new StringBuilder(); StringBuilder numbers = new
 * StringBuilder();
 * 
 * for (int i = 0; i < input.length(); i++) { char ch = input.charAt(i); if
 * (Character.isLetter(ch)) { alphabetCount++; alphabets.append(ch); } else if
 * (Character.isDigit(ch)) { numberCount++; numbers.append(ch); } else {
 * specialCharCount++; } }
 * 
 * System.out.println("Alphabet count: " + alphabetCount);
 * System.out.println("Number count: " + numberCount);
 * System.out.println("Special character count: " + specialCharCount);
 * System.out.println("Alphabets: " + alphabets.toString());
 * System.out.println("Numbers: " + numbers.toString()); } }
 */
 