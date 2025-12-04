package in.sajid.test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class EmlpoyeeTest {

	public static void main(String[] args) {
		List<Employee1> employeeList = new ArrayList<Employee1>();
		
		employeeList.add(new Employee1(111, "Jiya Brein", 32, "Female", "HR", 2011, 25000.0));
		employeeList.add(new Employee1(122, "Paul Niksui", 25, "Male", "Sales And Marketing", 2015, 13500.0));
		employeeList.add(new Employee1(133, "Martin Theron", 29, "Male", "Infrastructure", 2012, 18000.0));
		employeeList.add(new Employee1(144, "Murali Gowda", 28, "Male", "Product Development", 2014, 32500.0));
		employeeList.add(new Employee1(155, "Nima Roy", 27, "Female", "HR", 2013, 22700.0));
		employeeList.add(new Employee1(166, "Iqbal Hussain", 43, "Male", "Security And Transport", 2016, 10500.0));
		employeeList.add(new Employee1(177, "Manu Sharma", 35, "Male", "Account And Finance", 2010, 27000.0));
		employeeList.add(new Employee1(188, "Wang Liu", 31, "Male", "Product Development", 2015, 34500.0));
		employeeList.add(new Employee1(199, "Amelia Zoe", 24, "Female", "Sales And Marketing", 2016, 11500.0));
		employeeList.add(new Employee1(200, "Jaden Dough", 38, "Male", "Security And Transport", 2015, 11000.5));
		employeeList.add(new Employee1(211, "Jasna Kaur", 27, "Female", "Infrastructure", 2014, 15700.0));
		employeeList.add(new Employee1(222, "Nitin Joshi", 25, "Male", "Product Development", 2016, 28200.0));
		employeeList.add(new Employee1(233, "Jyothi Reddy", 27, "Female", "Account And Finance", 2013, 21300.0));
		employeeList.add(new Employee1(244, "Nicolus Den", 24, "Male", "Sales And Marketing", 2017, 10700.5));
		employeeList.add(new Employee1(255, "Ali Baig", 23, "Male", "Infrastructure", 2018, 12700.0));
		employeeList.add(new Employee1(266, "Sanvi Pandey", 26, "Female", "Product Development", 2015, 28900.0));
		employeeList.add(new Employee1(277, "Anuj Chettiar", 31, "Male", "Product Development", 2012, 35700.0));
		
		// How many male and female employees are there in the organization? -> name,age
		// & count of female employee
		// find employee in format <name, gender> ?
		Map<String, Long> noOfMaleFemale = employeeList.stream().collect(Collectors.groupingBy(Employee1::getGender, Collectors.counting()));
		System.out.println("Number of male & Female employees are::" + noOfMaleFemale);
		System.out.println();
		
		// Print the name of all departments in the organization?
		System.out.println("Name of the Departments are: ");
		employeeList.stream().map(Employee1::getDepartment).distinct().forEach(System.out::println);
		employeeList.stream().map(e -> e.getDepartment()).distinct().forEach(System.out::println);
		System.out.println();
		
		// What is the average age of male and female employees?
		Map<String, Double> avgAge = employeeList.stream().collect(Collectors.groupingBy(Employee1::getGender, Collectors.averagingDouble(Employee1::getAge)));
		Map<String, Double> avgAge1 = employeeList.stream().collect(Collectors.groupingBy(e1 -> e1.getGender(), Collectors.averagingDouble(e1 -> e1.getAge())));
		System.out.println("Average age of Male & Female:: ");
		System.out.println(avgAge);
		System.out.println(avgAge1);
		System.out.println();
		
		// Get the details of highest paid employee in the organization?
		Optional<Employee1> salaryWrapper = employeeList.stream()
				.collect(Collectors.maxBy(Comparator.comparingDouble(Employee1::getSalary)));
		Employee1 highestSalary = salaryWrapper.get();
		System.out.println("Employee with highest paid salary: "+highestSalary);
		System.out.println();
		
		// Get the names of all employees who have joined after 2015?
		// find alternative
		System.out.println("Employees joining after 2015 are:: ");
		employeeList.stream().filter(e -> e.getYearOfJoining() > 2015)
		.map(Employee1::getName).forEach(System.out::println);
		System.out.println();
		
		// Count the number of employees in each department?
		Map<String, Long> employeeCountByDept = employeeList.stream()
				.collect(Collectors.groupingBy(Employee1::getDepartment, Collectors.counting()));
		System.out.println("Number of Employees in each department:: ");
		System.out.println(employeeCountByDept);
		System.out.println();
		
		// alternative
		Set<Entry<String, Long>> entrySet = employeeCountByDept.entrySet();
		for(Entry<String, Long> entry : entrySet) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		System.out.println();
		
		// Get the details of youngest male employee in the product development department?
		
		// What is the average salary of male and female employees?
		Map<String, Double> avgSalaryOfMaleFemaleEmp = employeeList.stream().collect(Collectors.groupingBy(Employee1::getGender,Collectors.averagingDouble(Employee1::getSalary)));
		System.out.println("Average Salary of male & female employee::" + avgSalaryOfMaleFemaleEmp);
		System.out.println();
		}
		
	}

}
