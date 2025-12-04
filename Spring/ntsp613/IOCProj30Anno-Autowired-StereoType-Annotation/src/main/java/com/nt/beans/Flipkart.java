package com.nt.beans;

import java.util.Arrays;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.nt.beans1.Courier;

@Component("fpkt")
public class Flipkart {
	
	@Autowired
	private Courier courier;
	
	public Flipkart() {
		System.out.println("Flipkart :: 0-param constructor");
	}
	
	// business method
	public String shopping(String items[], float prices[]) {
		float billAmount = 0.0f;
		for(float p : prices)
			billAmount = billAmount + p;
		// generate order Id
		int oid = new Random().nextInt(1000);
		// use courier
		String msg = courier.deliver(oid);
		String finalMsg = Arrays.toString(items) + " are shopped having prices of " +Arrays.toString(prices)+ " with bill amount :: "+billAmount+ " --->"+msg; 
		return finalMsg;
	}

	@Override
	public String toString() {
		return "Flipkart [courier=" + courier + "]";
	}
	
	
}
