package in.sajid.test;

import java.util.Arrays;
import java.util.List;

public class PalindromeCheck {
	public static void main(String[] args) {
	List<String> words = Arrays.asList("madam", "racecar", "apple");
	boolean allPalindromes = words.stream()
			.allMatch(word ->
			word
			.equals(new StringBuilder(word).reverse().toString()));
	System.out.println("All Palindromes: " + allPalindromes);
	}
}
