package in.sajid.test;

public class EmployeeGroupBy {
	
	String department;
	String name;
	
	public EmployeeGroupBy(String department, String name) {
		super();
		this.department = department;
		this.name = name;
	}

	public String getDepartment() {
		return department;
	}

	public String getName() {
		return name;
	}

	@Override
	public String toString() {
		return "EmployeeGroupBy [department=" + department + ", name=" + name + "]";
	}

}

