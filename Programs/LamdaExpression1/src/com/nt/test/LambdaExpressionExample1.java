//Java Lambda Expression Example: No Parameter
package com.nt.test;

import com.nt.interf.Sayable1;

public class LambdaExpressionExample1 {
	public static void main(String[] args) {
		Sayable1 s = () -> {
			return "I have nothing to say";
		};
		System.out.println(s.say());
	}

}
