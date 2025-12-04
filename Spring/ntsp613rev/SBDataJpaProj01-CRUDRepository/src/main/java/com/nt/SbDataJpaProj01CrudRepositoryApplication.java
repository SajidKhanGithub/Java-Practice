package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.dao.DataAccessException;

import com.nt.entity.CoronaVaccine;
import com.nt.service.ICoronaVaccineMgmtService;

@SpringBootApplication
public class SbDataJpaProj01CrudRepositoryApplication {

	public static void main(String[] args) {

		// get access to IOC container
		ApplicationContext ctx = SpringApplication.run(SbDataJpaProj01CrudRepositoryApplication.class, args);

		// get service class object
		ICoronaVaccineMgmtService service = ctx.getBean("vaccineMgmtService", ICoronaVaccineMgmtService.class);

		// invoke methods
		/*	try {
				// create Entity class object
				// CoronaVaccine vaccine = new CoronaVaccine(1L, "Covaxin", "Bharat-BioTech",
				// "India", 234.0, 3);
				CoronaVaccine vaccine = new CoronaVaccine("Covaxin", "Bharat-BioTech", "India", 234.0, 3);
		
				// call b.method
				System.out.println(service.registerVaccine(vaccine));
			} catch (DataAccessException dae) {
				dae.printStackTrace();
			} catch (Exception e) {
				e.printStackTrace();
			}
			// close container
			((ConfigurableApplicationContext) ctx).close();*/
	}

}
