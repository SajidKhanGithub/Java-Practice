package com.nt.beans;

import java.util.Date;

public class WishMessageGenerator {
	//bean property/attribute
	private Date date; //after injection it holds System date and time
	static {
		System.out.println("WishMessageGenerator::static block)");
	}
	public WishMessageGenerator(Date date) {
		System.out.println("WishMessageGenerator::1-param constructor");
		this.date=date;
	}
	//business method
	public String generateWishMessage(String user) {
		System.out.println("WishMessageGenerator.generateWishMessage()");
		//get hour of the day
		int hour=date.getHours();//24 hour format
		//generate wish message
		if(hour<12)
			return "Good Morning"+user;
		else if(hour<16)
			return "Good AfterNoon"+user;
		else if(hour<20)
			return "Good Evening"+user;
		else
			return "Good Night"+user; 
	}

}
