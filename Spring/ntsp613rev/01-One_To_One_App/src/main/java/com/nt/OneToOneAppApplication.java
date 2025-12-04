package com.nt;

import java.time.LocalDate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.entity.Passport;
import com.nt.entity.Person;
import com.nt.repo.PersonRepo;

@SpringBootApplication
public class OneToOneAppApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(OneToOneAppApplication.class, args);
		
		/*	Passport passport = new Passport();
			passport.setPassportId(201);
			passport.setPassportNum("KBK123");
			passport.setIssuedDate(LocalDate.now());
			passport.setExpiryDate(LocalDate.now().plusYears(10));
			
			Person person = new Person();
			person.setPersonId(101);
			person.setPersonName("Sajid");
			person.setDob(LocalDate.now().minusYears(20));
			
			passport.setPerson(person);
			person.setPassport(passport);
			
			PersonRepo personRepo = context.getBean(PersonRepo.class);
			personRepo.save(person);
			System.out.println("Record inserted....."); */
		
    		PersonRepo personRepo = context.getBean(PersonRepo.class);
//		    personRepo.deleteById(101);
    	
    		personRepo.findById(101);
	}

}
