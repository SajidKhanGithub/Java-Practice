package in.string;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class FakeImmutablePerson {
	
	private final String name;
    private final int age;
    private final Date birthDate; // mutable object
    private final List<String> addresses; // mutable object
    
    public FakeImmutablePerson(String name, int age, Date birthDate, List<String> addresses) {
        // Input validation
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        if (birthDate == null) {
            throw new IllegalArgumentException("Birth date cannot be null");
        }
        if (addresses == null) {
            throw new IllegalArgumentException("Addresses cannot be null");
        }
        
        this.name = name;
        this.age = age;
        
        // VIOLATION: Storing reference to mutable Date object directly
        this.birthDate = birthDate;
        
        // VIOLATION: Storing reference to mutable List directly
        this.addresses = addresses;
    }
    
 // Proper getters for immutable fields
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    // VIOLATION: Returning reference to mutable Date object directly
    public Date getBirthDate() {
        return birthDate;
    }
    
    // VIOLATION: Returning reference to mutable List directly
    public List<String> getAddresses() {
        return addresses;
    }
    
    @Override
    public String toString() {
        return "FakeImmutablePerson{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", birthDate=" + birthDate +
                ", addresses=" + addresses +
                '}';
    }
    
    public static void main(String[] args) {
        // Demonstration of how this class can be modified externally
        Date originalDate = new Date();
        List<String> originalAddresses = new ArrayList<>();
        originalAddresses.add("123 Main St");
        
        FakeImmutablePerson person = new FakeImmutablePerson("John Doe", 30, originalDate, originalAddresses);
        
        System.out.println("Original person: " + person);
        
        // Modifying the original Date object
        originalDate.setTime(0); // Set to epoch time (Jan 1, 1970)
        
        // Modifying the original List
        originalAddresses.add("456 Hacker St");
        
        // The person object has been changed despite being "immutable"
        System.out.println("Modified person: " + person);
        
        // Another way to modify through the getter
        person.getBirthDate().setTime(123456789);
        person.getAddresses().add("789 Malicious Rd");
        
        System.out.println("Further modified person: " + person);
        
    }


}
