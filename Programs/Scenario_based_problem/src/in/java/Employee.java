package in.java;

public class Employee {
	int e_id;
    int manager_id;
    String designation;
    
    public Employee() {
		// TODO Auto-generated constructor stub
	}

	public Employee(int e_id, int manager_id, String designation) {
		super();
		this.e_id = e_id;
		this.manager_id = manager_id;
		this.designation = designation;
	}

	public int getE_id() {
		return e_id;
	}

	public void setE_id(int e_id) {
		this.e_id = e_id;
	}

	public int getManager_id() {
		return manager_id;
	}

	public void setManager_id(int manager_id) {
		this.manager_id = manager_id;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	@Override
	public String toString() {
		return "Employee [e_id=" + e_id + ", manager_id=" + manager_id + ", designation=" + designation + "]";
	}
    
    
}
