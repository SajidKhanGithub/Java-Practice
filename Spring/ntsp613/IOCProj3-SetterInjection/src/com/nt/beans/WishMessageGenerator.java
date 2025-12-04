package com.nt.beans;

import java.util.Date;

public class WishMessageGenerator {
	//bean property or attribute
	private Date date; //after injection it holds sys date and time
	
	static {
		System.out.println("WishmessageGenerator::static block");
	}
	public WishMessageGenerator() {
		System.out.println("WishMessageGenerator::0-param constructor");
	}
	//setter method for setter injection
	public void setDate(Date date) {
		System.out.println("WishMessageGenerator.setDate(-)");
		this.date = date;
	}
	//business method
	public String generateWishMessage(String user) {
		System.out.println("WishMessageGenerator.generateWishMessage()");
		//get hour of the day
		int hour=date.getHours(); //24 hours format
		//generate wishmessage
		if(hour<12)
			return "Good Morning::"+user;
		else if(hour<16)
			return "Good AfterNoon::"+user;
		else if(hour<20)
			return "Good AfterNoon::"+user;
		else
			return "Good Night"+user;
	}
}
