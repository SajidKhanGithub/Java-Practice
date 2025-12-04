package com.nt.test;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;

import com.nt.beans.WishMessageGenerator;

public class ConstructorInjectionTest {

	public static void main(String[] args) {
		/*
		 * // hold the name and location of spring bean cfg file FileSystemResource
		 * resource = new FileSystemResource("src/com/nt/cfgs/applicationContext.xml");
		 * 
		 * // create IOC container XmlBeanFactory factory = new
		 * XmlBeanFactory(resource);
		 */
		// hold name & location of spring bean file
	//	Resource res=new FileSystemResource("src/com/nt/cfgs/applicationContext.xml");
	//	Resource res=new FileSystemResource("E:\\Workspaces\\Spring\\ntsp613rev\\IOCProj04-ConstructorInjection2\\src\\com\\nt\\cfgs\\applicationContext.xml");
	//	Resource res=new ClassPathResource("com/nt/cfgs/applicationContext.xml");
		Resource res=new ClassPathResource("applicationContext.xml");
		
		//create  IOC container
				BeanFactory factory=new XmlBeanFactory(res);

		// get target spring bean class obj
		WishMessageGenerator generator = (WishMessageGenerator) factory.getBean("wmg");
		System.out.println("Result:: " + generator.generateWishMessage("Sajid"));
	}

}
