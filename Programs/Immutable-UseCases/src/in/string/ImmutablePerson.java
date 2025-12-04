package in.string;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class ImmutablePerson {
	
	// Rule 1: Declare the class as final so it can't be extended
    // Rule 2: Make all fields final and private
    private final String name;
    private final int age;
    private final Date birthDate; // mutable object
    private final List<String> addresses; // mutable object
    
    /**
     * Rule 3: Set values only through constructor
     * Rule 8: Never store references to external mutable objects - create defensive copies
     */
    public ImmutablePerson(String name, int age, Date birthDate, List<String> addresses) {
        // Validate required fields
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
        
        // Create defensive copy of mutable Date object
        this.birthDate = new Date(birthDate.getTime());
        
        // Create defensive copy of mutable List
        this.addresses = new ArrayList<>(addresses);
    }
    
    // Rule 4: Don't provide setters
    
    // Only provide getters
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    /**
     * Rule 5: Don't allow mutable objects to be changed
     * Rule 6: Don't share references to mutable objects
     * Rule 7: Return defensive copies of mutable objects
     */
    public Date getBirthDate() {
        return new Date(birthDate.getTime()); // Return a copy
    }
    
    /**
     * Rule 5: Don't allow mutable objects to be changed
     * Rule 6: Don't share references to mutable objects
     * Rule 7: Return defensive copies or unmodifiable views
     */
    public List<String> getAddresses() {
        // Return an unmodifiable view of the list
        return Collections.unmodifiableList(new ArrayList<>(addresses));
    }
    
    // Example method that needs to work with the mutable field internally
    public String getFirstAddress() {
        // No need to copy here as we're just returning a String
        return addresses.isEmpty() ? "" : addresses.get(0);
    }
    
    // For any method that would modify state, return a new instance instead
    public ImmutablePerson withAddedAddress(String newAddress) {
        if (newAddress == null || newAddress.trim().isEmpty()) {
            throw new IllegalArgumentException("Address cannot be null or empty");
        }
        
        List<String> newAddresses = new ArrayList<>(this.addresses);
        newAddresses.add(newAddress);
        return new ImmutablePerson(this.name, this.age, this.birthDate, newAddresses);
    }
    
    @Override
    public String toString() {
        return "ImmutablePerson{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", birthDate=" + birthDate +
                ", addresses=" + addresses +
                '}';
    }

}
