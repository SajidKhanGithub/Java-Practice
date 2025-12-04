package in.sajid.test;

import java.util.Arrays;
import java.util.List;

public class EmployeeMain {

	public static void main(String[] args) {
		List<Employee> employee = Arrays.asList(
				new Employee("rajesh", 23, 23000),
				new Employee("mohan", 21, 29000),
				new Employee("amrita", 25, 13000));
		//write a program to find the average salary of employees older than 20 using Java 8.
		double d = employee.stream()
				.filter(
						e -> e.getAge()>20)
				.mapToDouble(s ->s.getSalary())
				.average()
				.orElse(0.0);
		System.out.println("Average Salary of employee is "+d);
	}

}
