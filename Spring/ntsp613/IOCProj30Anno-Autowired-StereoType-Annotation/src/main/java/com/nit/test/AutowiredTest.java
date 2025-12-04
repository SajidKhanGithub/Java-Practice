package com.nit.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.nt.beans.Flipkart;

public class AutowiredTest {

	public static void main(String[] args) {
		// create IOC container
		ApplicationContext ctx = new ClassPathXmlApplicationContext("com/nt/cfgs/applicationContext.xml");
		// get target bean obj
		Flipkart fpkt = ctx.getBean("fpkt", Flipkart.class);
		System.out.println(fpkt);
		// invoke methods
		String msg = fpkt.shopping(new String[] {"shirt", "trouser", "shoe"}, new float[] {1799.0f, 2499.0f, 2000.0f});
		System.out.println(msg);
		// close container
		((AbstractApplicationContext) ctx).close();
	}

}
