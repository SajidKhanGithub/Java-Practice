package com.sajid.Test;

public class Test implements Left,Right{
	public void m1() {
		 System.out.println("Inside test class method");
		 Left.super.m1();
		 Right.super.m1();
	 }
	 public static void main(String[] args) {
		Test t = new Test();
		t.m1();
	}

}
