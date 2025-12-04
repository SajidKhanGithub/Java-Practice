package com.sajid.Test;

interface Interf{
	
	void abstractMethod();
	
	default void m1() {
		System.out.println("Inside default method");
	}
}
public class Program1 implements Interf{
	public static void main(String[] args) {
		Program1 p = new Program1();
		p.m1();
		p.abstractMethod();
	}

	@Override
	public void abstractMethod() {
		System.out.println("Abstract Method implemented");
		
	}

}
