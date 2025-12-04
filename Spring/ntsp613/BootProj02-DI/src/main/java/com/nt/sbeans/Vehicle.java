package com.nt.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("vehicle")
public class Vehicle {
	@Autowired
	@Qualifier("pEngine")
	private IEngine engine;
	
	public Vehicle() {
		System.out.println("Vehicle::0-param constructor");
	}
	
	//b.method
	public void journey(String startPlace, String destPlace) {
		engine.start();
		System.out.println("Journey is started at : "+startPlace);
		System.out.println("Journey is going on..............");
		engine.stop();
		System.out.println("Journey is ended at : "+destPlace);
	}

}
