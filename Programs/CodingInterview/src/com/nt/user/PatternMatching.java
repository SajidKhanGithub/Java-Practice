package com.nt.user;

import java.util.Arrays;

public class PatternMatching {

	public static void main(String[] args) {
		
		// we need to find any string which contains the given string pattern
		String[] strs = {"flies", "flyover", "flower"};
		
		String res = Arrays.stream(strs).filter(s -> s.contains("fly"))
				.findAny().orElseGet(() -> "");
		
		boolean isMatched = Arrays.stream(strs).anyMatch(s -> s.contains("fl"));
		System.out.println(res);
		System.out.println(isMatched);
	}

}
