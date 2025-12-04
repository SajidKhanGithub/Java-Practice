package com.nt.beans;

import java.util.Arrays;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Flipkart {
	
	//@Autowired
	//@Qualifier("dtdc")
	//@Qualifier("x") outdated
	private Courier courier;
	
	
	/*
	 * @Autowired
	 * 
	 * @Qualifier("dtdc") public void setCourier(Courier courier) {
	 * System.out.println("Flipkart.setCourier()"); this.courier = courier; }
	 */
	  
	/*
	 * @Autowired
	 * 
	 * @Qualifier("dtdc") public void assign(Courier courier) {
	 * System.out.println("Flipkart.assign()"); this.courier = courier; }
	 */
	
	 
	@Autowired
	//@Qualifier("dtdc") -->not allowed on the top of constructor 
	public Flipkart(@Qualifier("dhl")Courier cr) {
		System.out.println("Flipkart::1-param constructor");
		this.courier = cr;
	}
	//b.method
	public String shopping(String items[],float prices[]) {
		float billAmt=0.0f;
		for(float p:prices)
			billAmt=billAmt+p;
		//generate order id
		int oid=new Random().nextInt(1000);
		//use courier
		String msg=courier.deliver(oid);
		String finalMsg=Arrays.toString(items)+"are shopped having prices"+Arrays.toString(prices)+"with bill Amt::"+billAmt+"==>"+msg;
		return finalMsg;
	}
	@Override
	public String toString() {
		return "Flipkart [courier=" + courier + "]";
	}
	
	

}
