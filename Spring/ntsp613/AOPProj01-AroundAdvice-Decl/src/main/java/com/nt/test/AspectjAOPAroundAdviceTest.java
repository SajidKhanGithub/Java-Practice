package com.nt.test;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.nt.service.BankService;

public class AspectjAOPAroundAdviceTest {

	public static void main(String[] args) {
		//create IOC Container
		ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext("com/nt/cfgs/applicationContext.xml");
		//get proxy class obj
		BankService proxy=ctx.getBean("bankService",BankService.class);
		//invoke the methods
		System.out.println("Simple Intrest amount::"+proxy.calcSimpleInterestAmount(100000, 2, 12));
		System.out.println("===================");
		System.out.println("Simple Intrest amount1::"+proxy.calcSimpleInterestAmount(100000, 2, 12));
		System.out.println("===============");
		System.out.println("Compound Intrest::"+proxy.calcCompoundInterestAmount(100000,2, 12));
		System.out.println("====================");
		System.out.println("compound Intrest amount1::"+proxy.calcCompoundInterestAmount(100000, 2, 12));
		//close container
		ctx.close();
	}

}
