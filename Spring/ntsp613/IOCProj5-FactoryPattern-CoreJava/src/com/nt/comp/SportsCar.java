package com.nt.comp;

public class SportsCar implements ICar {

	@Override
	public void drive() {
		System.out.println("Driving Car");
	}

	@Override
	public void addAccessories() {
		System.out.println("Fitting Accesories to Sports Car");
		
	}

}
