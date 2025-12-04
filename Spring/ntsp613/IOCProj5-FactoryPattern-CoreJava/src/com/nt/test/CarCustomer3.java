package com.nt.test;

import com.nt.comp.ICar;
import com.nt.factory.CarFactory;

public class CarCustomer3 {
	public static void main(String[] args) {
		//get car
		ICar car=CarFactory.getInstance("luxory");
		System.out.println(car.getClass());
		car.drive();
		car.addAccessories();
	}

}
