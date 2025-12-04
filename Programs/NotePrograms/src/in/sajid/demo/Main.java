package in.sajid.demo;

import java.util.ArrayList;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		
		List<Employee> empList = new ArrayList<>();
		
		Address1 address1 = new Address1("Street 1", "City 1", 12345);
        Employee emp1 = new Employee(address1, "John", 30);

        Address1 address2 = new Address1("Street 2", "City 2", 67890);
        Employee emp2 = new Employee(address2, "Jane", 35);

        empList.add(emp1);
        empList.add(emp2);
        
        int pincodeToSearch = 67890;
        List<Employee> employeesWithPincode = Employee.getEmployeesByPincode(empList, pincodeToSearch);
     // Display the details of employees with the given pincode
        for (Employee employee : employeesWithPincode) {
            System.out.println("Name: " + employee.getName());
            System.out.println("Age: " + employee.getAge());
            System.out.println("Address: " + employee.getAddress().getStreetName() + ", " +
                    employee.getAddress().getPlace() + ", " +
                    employee.getAddress().getPincode());
            System.out.println();
        }
	}

}
