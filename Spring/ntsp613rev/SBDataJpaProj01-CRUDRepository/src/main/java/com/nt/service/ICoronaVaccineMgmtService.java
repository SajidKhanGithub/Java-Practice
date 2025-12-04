package com.nt.service;

import java.util.Optional;

import com.nt.entity.CoronaVaccine;

public interface ICoronaVaccineMgmtService {
	public String registerVaccine(CoronaVaccine vaccine);
	public Iterable<CoronaVaccine> registerInBatch(Iterable<CoronaVaccine> vaccines);
	public long getVaccinesCount();
	public boolean checkVaccineAvailabilityByRegNo(long regNo);
	public Iterable<CoronaVaccine> fetchAllDetails();
	public Optional<CoronaVaccine> fetchVaccineById(Long regNo);
	public String removeVaccineById(Long id);
	public String removeVaccineByObject(CoronaVaccine vaccine);
//	public String removeVaccineByIds(Iterable<Long> ids);
	public String removeAllVaccines(); 
}
