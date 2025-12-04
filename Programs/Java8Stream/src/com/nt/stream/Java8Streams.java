package com.nt.stream;

import java.util.Arrays;
import java.util.List;

public class Java8Streams {

	public static void main(String[] args) {
		// Count the empty strings 
		List<String> strList = Arrays.asList("abc", "", "bcd", "", "defg", "jk");
		long count = strList.stream() .filter(x -> x.isEmpty()) .count();
		System.out.printf("List %s has %d empty strings %n", strList, count);
		
		// Count String with length more than 3
		long num=strList.stream().filter(x->x.length()> 3).count();
		System.out.printf("List %s has %d strings of length more than 3 %n", strList, num);
		System.out.printf("List has strings of length more than 3 ", +num);
		

	}

}
