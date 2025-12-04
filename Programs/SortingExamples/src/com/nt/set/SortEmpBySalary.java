package com.nt.set;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SortEmpBySalary {

	public static void main(String[] args) {
		
		List<Employee> list = new ArrayList<>();
		list.add(new Employee("Sajid", 2000.0));
		list.add(new Employee("Ajit", 5000.0));
		list.add(new Employee("Sahil", 1000.0));
		list.add(new Employee("Kafil", 5500.0));
		list.add(new Employee("Atis", 200.0));
		
		List<Employee> ascList = list.stream()
				.sorted((e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary()))
				.collect(Collectors.toList());
		System.out.println("Employee with sorted salary in ascending order:");
		System.out.println(ascList);
		System.out.println();
		
		List<Employee> descList = list.stream()
				.sorted((e1, e2) -> Double.compare(e2.getSalary(), e1.getSalary()))
				.collect(Collectors.toList());
		System.out.println("Employee with sorted salary in descending order:");
		System.out.println(descList);
		System.out.println();
		
		List<Employee> sortedListAsc = list.stream().sorted(Comparator.comparingDouble(Employee::getSalary))
				.collect(Collectors.toList());
		System.out.println("After sorting in ascending order: "+sortedListAsc);
		System.out.println();
		
		List<Employee> sortedListDesc = list.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
				.collect(Collectors.toList());
		System.out.println("After sorting in descending order: "+sortedListDesc);
		System.out.println();
		
		Optional<Employee> optional = list.stream().collect(Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)));
		Employee highestSalary = optional.get();
		System.out.println("Employee having maximum salary: "+highestSalary);
		
	}

}
