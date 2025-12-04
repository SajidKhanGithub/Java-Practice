package com.nt.test;

import com.nt.interf.Addable;

public class LambdaExpressionAddable {

	public static void main(String[] args) {
	 // Lambda expression without return keyword. 
		Addable a1 = (a,b) -> (a+b);
		System.out.println("Sum "+a1.add(10, 20));
		
		 // Multiple parameters with data type in lambda expression  
        Addable ad2 = (int a,int b) -> (a+b);  
        System.out.println("Sum "+ad2.add(100,200));  
        
        //multiple expression with return keyword
        Addable ad3 = (int a,int b) ->{
        	return (a+b);
        };
        System.out.println("Sum "+ad3.add(5, 7));

	}

}
