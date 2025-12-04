package in.nareshit.raghu.service;

import java.util.List;

import in.nareshit.raghu.entity.Employee;

public interface EmployeeServiceInterface {
	
	public Employee addEmployee(Employee employee);
	public List<Employee> getAllEmployees();
	public Employee getEmpById(Long empidL);
	public void deleteEmpById(Long empidL);
	

}
