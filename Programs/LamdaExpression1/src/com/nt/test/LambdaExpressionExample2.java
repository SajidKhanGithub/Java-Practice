package com.nt.test;

import com.nt.interf.Sayable2;

public class LambdaExpressionExample2 {

	public static void main(String[] args) {
		Sayable2 s1 = (name) -> {
			return "Hello " + name;
		};
		System.out.println(s1.Say("Sajid"));

		Sayable2 s2 = name -> {
			return "hello " + name;
		};
		System.out.println(s2.Say("lol"));

	}
}