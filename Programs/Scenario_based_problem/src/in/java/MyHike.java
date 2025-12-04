package in.java;

import java.util.Arrays;
import java.util.List;

public class MyHike {

	public static void main(String[] args) {
		List<EmployeeHike> employees = Arrays.asList(
	            new EmployeeHike(1, "John", 50000, 4),
	            new EmployeeHike(2, "Jane", 60000, 2),
	            new EmployeeHike(3, "Bob", 70000, 5),
	            new EmployeeHike(4, "Alice", 55000, 3),
	            new EmployeeHike(5, "Charlie", 80000, 4)
	        );
	        
		System.out.println("Original employees:");
		employees.forEach(System.out::println);
		System.out.println();
	        
	    List<EmployeeHike> updatedList = employees.stream()
	    		.map(MyHike::applyHike)
	    		.toList();
	    updatedList.forEach(System.out::println);
	}
	private static EmployeeHike applyHike(EmployeeHike e) {
		 if (e.getRating() > 3) {
			 e.setSalary(e.getSalary() * 1.10);
			 }
		 return e;
		 }
	}
