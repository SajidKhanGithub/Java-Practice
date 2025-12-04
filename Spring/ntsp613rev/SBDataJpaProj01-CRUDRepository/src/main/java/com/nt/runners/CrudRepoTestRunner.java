package com.nt.runners;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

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
		// invoke methods
		/*	try {
				// create Entity class object
				CoronaVaccine vaccine = new CoronaVaccine("Covishield", "Serum", "India", 500.0, 2);
				// call b.method
				System.out.println(service.registerVaccine(vaccine));
			} catch (DataAccessException dae) {
				dae.printStackTrace();
			} catch (Exception e) {
				e.printStackTrace();
			}*/
		
		// bulk insertion
		/*try {
		Iterable<CoronaVaccine> listVaccines=service.registerInBatch(List.of(new CoronaVaccine(
				"Sputnik", "Russie", "Russia", 500.0, 2)));
		Iterable<CoronaVaccine> listVaccines=service.registerInBatch(Arrays.asList(new CoronaVaccine(
				"Sputnik", "Russie", "Russia", 500.0, 2),
				new CoronaVaccine(
						"Phizer", "pyzer", "USA", 600.0, 2),
				new CoronaVaccine(
						"Moderna", "moderna", "USA", 550.0, 2)
					));
		System.out.println("The Regno are ");
		listVaccines.forEach(vaccine -> System.out.println(vaccine.getRegNo()));
	}
		catch(DataAccessException dae) {
			dae.printStackTrace();
		}
	}*/
		/*	try {
			System.out.println("Records count "+service.getVaccinesCount());
			}
			catch(DataAccessException dae) {
				dae.printStackTrace();
			}
			
			try {
				System.out.println("7 regNo available? "+service.checkVaccineAvailabilityByRegNo(7));
				}
				catch(DataAccessException dae) {
					dae.printStackTrace();
				}*/
		/*try {
		System.out.println("===========================findAll()=============================");
		Iterable<CoronaVaccine> itList = service.fetchAllDetails();
		itList.forEach(vaccine -> {          // forEach with Lambda
			System.out.println(vaccine);
		});
		System.out.println("-------------------------------------");
		service.fetchAllDetails().forEach(vaccine -> System.out.println(vaccine)); // forEach with improved lambda
		System.out.println("..................................................");
		service.fetchAllDetails().forEach(System.out::println); // forEach with method reference
		Arrays.asList(service.fetchAllDetails()).stream().forEach(System.out::println); //using streaming api
		System.out.println(".......................");
		Arrays.asList(service.fetchAllDetails()).stream().map(vac1->vac1).forEach(System.out::println); //using streaming api
		}
		catch(DataAccessException dae) {
			dae.printStackTrace();
		}*/
		/*	try {
			System.out.println("===================findById===================");
			Optional<CoronaVaccine> fetchVaccine = service.fetchVaccineById(9L);
			if(fetchVaccine.isPresent())
				System.out.println(fetchVaccine.get());
			else
				System.out.println("record not found");
		}
			catch (DataAccessException dae) {
				dae.printStackTrace();
			}*/
		
		/*try {
			  System.out.println("============== findById(-)==================");
			     Optional<CoronaVaccine> opt=service.fetchVaccineById(9L);
			     if(opt.isPresent())
			    	 System.out.println(opt.get());
			         opt.orElseThrow(()-> new IllegalArgumentException("record not found"));
			    	 
			}
			catch(DataAccessException dae) {
				dae.printStackTrace();
			}*/
		
		/*CoronaVaccine vaccine=service.fetchVaccineById(22L).orElseThrow(()->new IllegalArgumentException("not available"));
		 System.out.println(vaccine);*/
		
		/*try {
			System.out.println(service.removeVaccineById(8L));
		}
		catch(DataAccessException dae) {
			dae.printStackTrace();
		}*/
		
		/*try {
			CoronaVaccine vaccine = new CoronaVaccine();
			vaccine.setRegNo(9L);
			System.out.println(service.removeVaccineByObject(vaccine));
		}
		catch(DataAccessException dae) {
			dae.printStackTrace();
		}*/
		
		try {
			System.out.println(service.removeAllVaccines());
		}
		catch(DataAccessException dae) {
			dae.printStackTrace();
		}
	}
}
