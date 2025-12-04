package in.java;

public class EmployeeHike {
	private int id;
    private String name;
    private double salary;
    private int rating;
	public EmployeeHike(int id, String name, double salary, int rating) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.rating = rating;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}
	@Override
	public String toString() {
		return "EmployeeHike [id=" + id + ", name=" + name + ", salary=" + salary + ", rating=" + rating + "]";
	}

}

