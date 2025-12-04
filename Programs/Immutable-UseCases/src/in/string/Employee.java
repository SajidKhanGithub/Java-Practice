package in.string;

import java.util.Date;

public class Employee {
	
	// Rule 1: Declare class as final so it can’t be extended
    // (Prevents subclasses from adding mutability)
    
    private final int id;             // Rule 2: Make fields private and final
    private final String name;        // String is immutable, safe to use
    private final Date joiningDate;   // Date is mutable, must be defensively copied

    // Rule 3: Set values using a parameterized constructor only
    public Employee(int id, String name, Date joiningDate) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (joiningDate == null) {
            throw new IllegalArgumentException("Joining date cannot be null");
        }

        this.id = id;
        this.name = name;

        // Rule 8: Never store references to external mutable objects passed to constructor
        // Rule 9: Make defensive copies before assigning
        this.joiningDate = new Date(joiningDate.getTime());
    }

    // Rule 4: Do not provide setters
    // No setters provided at all

    // Rule 5: Provide only getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // Rule 10: Return copies of mutable fields, not the original
    public Date getJoiningDate() {
        return new Date(joiningDate.getTime());  // Defensive copy
    }

    // Rule 6 & 7: No methods provided that modify the mutable objects or expose them directly

    // Optional: override toString() for easier debugging
    @Override
    public String toString() {
        return "Employee { id=" + id + ", name='" + name + "', joiningDate=" + joiningDate + " }";
    }

}
