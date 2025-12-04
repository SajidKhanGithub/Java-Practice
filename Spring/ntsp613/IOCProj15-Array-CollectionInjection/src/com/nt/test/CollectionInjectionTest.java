package com.nt.test;

import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;

import com.nt.beans.College;
import com.nt.beans.FruitStore;
import com.nt.beans.Student;

public class CollectionInjectionTest {

	public static void main(String[] args) {
		//create IOC container
		DefaultListableBeanFactory factory=new DefaultListableBeanFactory();
		XmlBeanDefinitionReader reader=new XmlBeanDefinitionReader(factory);
		reader.loadBeanDefinitions("com/nt/cfgs/applicationContext.xml");
		//get Bean obj
		College clg=factory.getBean("clg",College.class);
         System.out.println("clg data is::"+clg);
         System.out.println("------------------------------------------------------------");
         Student st=factory.getBean("st",Student.class);
         System.out.println(st);
         FruitStore store=factory.getBean("store",FruitStore.class);
         System.out.println(store);
         System.out.println("------------------------------------------------------------------");
	}

}
