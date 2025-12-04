package in.string;

public class MutableEmployee {
	
	private String name;
    private int age;

    public MutableEmployee(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Copy constructor
    public MutableEmployee(MutableEmployee other) {
        this.name = other.name;
        this.age = other.age;
    }

    // Getters only (no setters to simulate immutability externally)
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Optional: toString
    @Override
    public String toString() {
        return "MutableEmployee{name='" + name + "', age=" + age + '}';
    }

}
