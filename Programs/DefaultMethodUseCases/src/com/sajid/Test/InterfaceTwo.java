package com.sajid.Test;

public interface InterfaceTwo extends InterfaceOne{
	default void anyMethod()
    {
        System.out.println("Hi... From Interface Two");
    }

}
