package com.nt.test;

public interface InterfaceWithDefaultMethod {
	void abstractMethod();           
    
    default void defaultMethod()
    {
        System.out.println("It is a default method");
    }

}
