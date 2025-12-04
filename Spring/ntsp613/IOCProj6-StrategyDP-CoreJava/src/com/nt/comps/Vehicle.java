package com.nt.comps;

public final class Vehicle {
	private IEngine engg; //HAS-A property/composition
	
	public void setEngg(IEngine engg) {
		this.engg=engg;
	}
	public void journey(String sourcePlace,String destPlace) {
		engg.start();
		System.out.println("Journey started at::"+sourcePlace);
		engg.stop();
		System.out.println("Journey ended at::"+destPlace);
	}
	

}
