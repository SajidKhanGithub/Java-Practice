package com.nt.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nt.config.AppConfiguration;
import com.nt.service.MessageService;
import com.nt.setter.SetterBasedInjection;

public class AppTest {

	public static void main(String[] args) {
		String message = "Hi, good morning have a nice day!.";
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(AppConfiguration.class);

        SetterBasedInjection bean = applicationContext.getBean(SetterBasedInjection.class);
        bean.setMessageService(MessageService);

	}

}
