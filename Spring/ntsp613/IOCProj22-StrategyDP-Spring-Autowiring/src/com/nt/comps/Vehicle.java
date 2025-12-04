//Vehicle.java (target class)
package com.nt.comps;

public final class Vehicle {
	private IEngine engg; //HAS-A property/composition
	public Vehicle() {
		System.out.println("Vehicle::0-param constructor");
	}
/*	public Vehicle(IEngine engg) {
		this.engg=engg;
		System.out.println("Vehicle::1-param constructor");
	}*/
	public  void setEngg(IEngine engg) {
		System.out.println("Vehicle.setEngg(-)");
		this.engg=engg;
	}
	public void journey(String sourcePlace,String destPlace) {
		engg.start();
		System.out.println("Journey started::"+sourcePlace);
		System.out.println("Journey is going on---------------------------");
		engg.stop();
		System.out.println("Journey ended::"+destPlace);
		
	}
			
}
