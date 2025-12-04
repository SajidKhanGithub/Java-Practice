package com.sajid.Test;

public class MyClass extends ClassOne implements InterfaceOne,InterfaceTwo {
	public static void main(String[] args) 
    {
        new MyClass().anyMethod();
		MyClass m = new MyClass();
		m.anyMethod();
		ClassOne one = new ClassOne();
		one.anyMethod();
    }

}
