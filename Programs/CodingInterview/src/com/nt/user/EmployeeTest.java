package com.nt.user;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeTest {

	public static void main(String[] args) {
		List<Employee> emp = new ArrayList<Employee>();

		Employee e1 = new Employee("Sajid", 25, 10000);
		Employee e2 = new Employee("Satish", 28, 20000);
		Employee e3 = new Employee("Satya", 29, 30000);
		Employee e4 = new Employee("Lellin", 30, 40000);
		Employee e5 = new Employee("pop", 25, 15000);

		emp.add(e1);
		emp.add(e2);
		emp.add(e3);
		emp.add(e4);
		emp.add(e5);

		System.out.println("Original salary::");
		System.out.println(emp);

		// use of stream api by java8
		// increase salary of employee whose age >25 by 10%
		List<Employee> incrementedSalary = emp.stream().map(e -> {
			if (e.getAge() > 25) {
				e.setSalary(e.getSalary() * 1.10);
			}
			return e;
		}).collect(Collectors.toList());
		System.out.println("Incremented salary::");
		System.out.println(incrementedSalary);

	}

}
