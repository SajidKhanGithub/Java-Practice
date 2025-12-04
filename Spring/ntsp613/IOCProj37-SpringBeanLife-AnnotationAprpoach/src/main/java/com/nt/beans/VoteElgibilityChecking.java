package com.nt.beans;

import java.util.Date;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.inject.Named;

import org.springframework.beans.factory.annotation.Value;

@Named("voting")
public class VoteElgibilityChecking {
	
	@Value("Raja")
	private String name;
	@Value("2")
	private  int age;
	private  Date  verificationDate;
	
	public VoteElgibilityChecking() {
		System.out.println("VoteElgibilityChecking.0-param constructor");
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setAge(int age) {
		this.age = age;
	}

	//init life cycle method (custom init method)
		@PostConstruct
		public void  myInit() {
			System.out.println("VoteElgibilityChecking.myInit()");
			//initialize those properties which are not partcipating in the injections
			 verificationDate=new Date();
			 // check wheather imp porperties are injected with correct values or not
			 if(name==null || name.equals("")||  age<=0 || age>=125)  //validation logic
				  throw new IllegalArgumentException("invalid inputs");
		}
		
		//b.method
		public  String  checkElgibility() {
			System.out.println("VoteElgibilityChecking.checkElgibility()");
			if(age<18)
				 return "Mr./Miss./Mrs."+name +"("+age+") u r not elgible for Voting  . Verified on "+verificationDate;
			else
				 return "Mr./Miss./Mrs."+name +"("+age+") u r  elgible  for voting  . Verified on "+verificationDate;
		}//method
		
		@PreDestroy
	    public void myDestroy() {
	    	System.out.println("VoteElgibilityChecking.myDestroy()");
	    	//nullify bean properties
	    	 name=null;
	    	 age=0;
	    	 verificationDate=null;
	    }//method


	
}

