package com.nt.test;

public class AnyClassTest extends AnyClass implements InterfaceWithDefaultMethod{

	public static void main(String[] args) {
		new AnyClassTest().abstractMethod();
		new AnyClassTest().defaultMethod();

	}

}
