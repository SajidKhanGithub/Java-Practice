package com.nt.user;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PatientTest {

	public static void main(String[] args) {
		
		Patient p1 = new Patient("P1", 20, "Corona", 18000);
		Patient p2 = new Patient("P2", 26, "fever", 6000);
		Patient p3 = new Patient("P3", 29, "Corona", 8000);
		Patient p4 = new Patient("P4", 23, "Corona", 12000);
		
		List<Patient> patients = Arrays.asList(p1, p2, p3,p4);
		//find list of all the patients who are suffering from "corona"
		List<String> collect = patients.stream().filter(x -> x.getDiseaseName().equalsIgnoreCase("corona"))		
		.map(v -> v.getName()).collect(Collectors.toList());
		System.out.println(collect);
		System.out.println("-----------------------------");
		
		//find patients who are suffering from corona in format <name, disease> ?
		Map<String, String> map = patients.stream().filter(x -> x.getDiseaseName().equalsIgnoreCase("corona"))
		.collect(Collectors.toMap(Patient::getName, Patient::getDiseaseName));
		System.out.println(map);
		System.out.println("------------------------------");
		
		//find only patient name who are suffering from corona ?
		patients.stream().filter(x -> x.getDiseaseName().equalsIgnoreCase("corona")).forEach(System.out::println);
		System.out.println("-------------------------------");

		//based on the corona disease find the patients who are <25 by age
		patients.stream().filter(x -> x.getAge() < 25).forEach(System.out::println);
		System.out.println("-----------------------------");
		
		//based on the corona disease find the patients names who are <25 by age ?
		patients.stream().filter(x -> x.getDiseaseName().equalsIgnoreCase("corona") && x.getAge() < 25)
		.forEach(System.out::println);
		System.out.println("-------------------------------");
		
		//find the average bill paid all three each corona patient
		Double avgBillPaid = patients.stream().filter(x -> x.getDiseaseName().equalsIgnoreCase("corona"))
		.collect(Collectors.averagingDouble(Patient::getBillAmount));
		System.out.println("Average bill paid by each corona patient:: "+avgBillPaid);
	}

}
