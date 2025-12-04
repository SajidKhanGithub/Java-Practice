package com.nt.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

import com.nt.entity.CoronaVaccine;
import com.nt.service.ICoronaVaccineMgmtService;

@Component
public class CrudRepoTestRunner implements CommandLineRunner {

	@Autowired
	private ICoronaVaccineMgmtService service;

	@Override
	public void run(String... args) throws Exception {
		/*
		try {
			Iterable<CoronaVaccine> fetchDetails = service.fetchDetails(false, "price", "name");
			fetchDetails.forEach(System.out::println);
		}
		catch(DataAccessException dae) {
			dae.printStackTrace();
		}*/
		
		/*try {
			service.fetchAllDetailsByPageNo(0, 2, false, "price").forEach(System.out::println);
		}
		catch(DataAccessException dae) {
			dae.printStackTrace();
		}*/
		
		try {
			service.fetchDetailsByPagination(4);
		}
		catch(DataAccessException dae) {
			dae.printStackTrace();
		}
		
	}
}
