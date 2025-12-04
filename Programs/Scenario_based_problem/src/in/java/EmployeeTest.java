package in.java;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeTest {

	public static void main(String[] args) {
		List<Employee> employees = new ArrayList<>();

        // Populate the employees list with the given employees
        employees.add(new Employee(1, 1, "CEO"));
        employees.add(new Employee(222, 1, "MD"));
        employees.add(new Employee(33, 222, "ED"));
        employees.add(new Employee(568, 33, "VP"));
        employees.add(new Employee(435, 568, "Manager"));
        employees.add(new Employee(987, 435, "Associate"));

        int id = 568;

        Map<Integer, List<Employee>> managerMap = employees.stream()
                .collect(Collectors.groupingBy(Employee::getManager_id));
        
//        System.out.println(managerMap);
     // Get the employee with the given ID
        Employee employee = employees.stream()
                .filter(e -> e.getE_id() == id)
                .findFirst()
                .orElse(null);

        if (employee == null) {
            // Employee with the given ID not found
            System.out.println("Employee with ID " + id + " not found");
            return;
        }
//        System.out.println(employee);
        
     // Get the levels above the employee
        List<String[]> aboveLevels = new ArrayList<>();
        int managerId = employee.getManager_id();
        while (managerMap.containsKey(managerId)) {
            Employee manager = managerMap.get(managerId).get(0);
            aboveLevels.add(new String[]{String.valueOf(manager.getE_id()), String.valueOf(manager.getManager_id()), manager.getDesignation()});
            managerId = manager.getManager_id();
        }
        System.out.println(aboveLevelsh);

	}

}
