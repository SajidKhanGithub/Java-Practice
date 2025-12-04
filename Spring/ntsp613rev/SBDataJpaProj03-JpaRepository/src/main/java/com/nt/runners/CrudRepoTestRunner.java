package com.nt.runners;

import java.util.List;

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
		
		/*try {
		//			CoronaVaccine vaccine = new CoronaVaccine("Sputnik", "Russie", "Russia", 600.0, 2);
		//			CoronaVaccine vaccine = new CoronaVaccine(2);
			CoronaVaccine vaccine = new CoronaVaccine();
			vaccine.setCompany("Russie");
			vaccine.setPrice(600.0);
			service.searchVaccinesByGivenData(vaccine, true, "price").forEach(System.out::println);
		}
		catch(DataAccessException dae) {
			dae.printStackTrace();
		}*/
		
		/*try {
			CoronaVaccine vaccine = service.getVaccineByRegNo(101L);
			if(vaccine != null) {
				System.out.println("Vaccine details:: "+vaccine);
			}
			else {
				System.out.println("Record not found");
			}
		}
		catch(DataAccessException dae) {
			dae.printStackTrace();
		}*/
		
		try {
			System.out.println(service.removeVaccinesByRegNos(List.of(202L,44L,66L)));
		}
		catch(DataAccessException dae) {
			dae.printStackTrace();
		}
		
	}
}
