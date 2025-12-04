package com.nt.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.service.ICoronaVaccineMgmtService;

@Component
public class CrudRepoTestRunner implements CommandLineRunner {

	@Autowired
	private ICoronaVaccineMgmtService service;

	@Override
	public void run(String... args) throws Exception {
		
//		service.fetchVaccinesByCompany("Serum").forEach(System.out::println);
		service.fetchVaccinesByPriceRange(400.0, 600.0).forEach(System.out::println);
	}
}
