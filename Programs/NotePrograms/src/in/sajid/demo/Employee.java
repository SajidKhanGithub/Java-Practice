package in.sajid.demo;

import java.util.List;
import java.util.stream.Collectors;

public class Employee {
	
	private Address1 address;
    private String name;
    private int age;
    
	public Employee(Address1 address, String name, int age) {
		super();
		this.address = address;
		this.name = name;
		this.age = age;
	}

	public Address1 getAddress() {
		return address;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}
    
	public static List<Employee> getEmployeesByPincode(List<Employee> employees, int pincode) {
		return employees.stream()
				.filter(employee -> employee.getAddress().getPincode() == pincode)
				.collect(Collectors.toList());
	}
    

}
