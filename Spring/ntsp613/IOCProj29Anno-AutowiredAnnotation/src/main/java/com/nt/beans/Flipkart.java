package com.nt.beans;

import java.util.Arrays;
import java.util.Date;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Flipkart {
	
	@Autowired(required = false)
	@Qualifier("dtdc")
	private Courier courier;
	@Autowired
	private Date date; 
	
	// injection through arbitrary methods
	/*
	 * @Autowired // 
	 * @Qualifier("dtdc") 
	 * public void assign(Courier cr) {
	 * System.out.println("Flipkart.assign()"); 
	 * this.courier = cr; }
	 */
	/* injection through setter injection by name mode
	 * @Autowired
	 * @Qualifier("dtdc")
	 *  public void setCourier(Courier courier) {
	 * System.out.println("Flipkart.setCourier()");
	 *  this.courier = courier; }
	 */
	
	public Flipkart() {
		System.out.println("Flipkart :: 0-param constructor");
	}
	// injection through parameterized constructor
	/*
	 * @Autowired //@Qualifier("dtdc") --> not allowed on the construtor public
	 * Flipkart(@Qualifier("dhl")Courier cr) {
	 * System.out.println("Flipkart 1-param constructor()"); this.courier = cr; }
	 */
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
		return "Flipkart [courier=" + courier + ", date=" + date + "]";
	}
	
}
