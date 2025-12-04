package in.string;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class Department {
	
	private final int id;
    private final String name;
    private final List<MutableEmployee> employees;  // Mutable collection
    private final Map<String, String> metadata;  // Mutable map

    public Department(int id, String name, List<MutableEmployee> employees, Map<String, String> metadata) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }

        if (employees == null || metadata == null) {
            throw new IllegalArgumentException("Collections cannot be null");
        }

        this.id = id;
        this.name = name;

        // Rule: Make deep copy of the list
        this.employees = employees.stream()
                .map(MutableEmployee::new) // Deep copy each Employee
                .collect(Collectors.collectingAndThen(Collectors.toList(), Collections::unmodifiableList)); // Make unmodifiable

        // Rule: Make copy of the map and make it unmodifiable
        this.metadata = Collections.unmodifiableMap(new HashMap<>(metadata));
    }

    // Getters with no setters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // Return unmodifiable list of copies
    public List<MutableEmployee> getEmployees() {
        return employees.stream()
                .map(MutableEmployee::new) // Return deep copies
                .collect(Collectors.toList()); // Can be unmodifiable if needed
    }

    public Map<String, String> getMetadata() {
        return new HashMap<>(metadata); // Return copy of map
    }

    @Override
    public String toString() {
        return "Department{id=" + id + ", name='" + name + "', employees=" + employees + ", metadata=" + metadata + '}';
    }

}
