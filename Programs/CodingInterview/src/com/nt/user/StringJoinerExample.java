package com.nt.user;

import java.util.StringJoiner;

public class StringJoinerExample {

	public static void main(String[] args) {
		/*
		 * output
		 * A,B,C
		 * P:Q
		 * A,B,C,P:Q*/
		
		StringJoiner sj1 = new StringJoiner(",", "[", "]");
		sj1.add("A").add("B").add("C");
		System.out.println(sj1); //A,B,C
		
		StringJoiner sj2 = new StringJoiner(":");
		sj2.add("P").add("Q");
		System.out.println(sj2); //P:Q
		
		sj1.merge(sj2);
		System.out.println(sj1); //A,B,C,P:Q
	}

}
