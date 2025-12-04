package com.nt.service;

import java.util.List;

import com.nt.entity.CoronaVaccine;

public interface ICoronaVaccineMgmtService {
	
	public List<CoronaVaccine> fetchVaccinesByCompany(String company);	
	public  List<CoronaVaccine> fetchVaccinesByPriceRange(double min,double max);
}
