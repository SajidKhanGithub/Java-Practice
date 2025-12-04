package com.nt.user;

import java.util.Arrays;
import java.util.List;

public class RemoveCharStartsndEndWithSameChar {

	public static void main(String[] args) {
		List<String> strings = Arrays.asList("ab", "aba", "xyx", "mno", "xyz", "pop");
		
		  strings.stream().filter(x -> x.length() > 0 &&
		  x.endsWith(String.valueOf(x.charAt(0)))) .forEach(System.out::println);
	}

}