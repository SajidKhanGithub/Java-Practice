package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.sbeans.Vehicle;

@SpringBootApplication
public class BootProj02DiApplication {

	public static void main(String[] args) {
		// get IOC container
		ApplicationContext ctx = SpringApplication.run(BootProj02DiApplication.class, args);
		// get target class obj ref
		Vehicle vehicle = ctx.getBean("vehicle", Vehicle.class);
		// invoke b.method
		vehicle.journey("Huderabad", "Bengaluru");
		// close IOC container
		((ConfigurableApplicationContext) ctx).close();
	}

}
