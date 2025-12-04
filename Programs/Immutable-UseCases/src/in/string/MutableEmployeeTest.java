package in.string;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MutableEmployeeTest {
	 public static void main(String[] args) {
	        List<MutableEmployee> empList = new ArrayList<>();
	        empList.add(new MutableEmployee("Sajid", 30));
	        empList.add(new MutableEmployee("Ali", 25));

	        Map<String, String> metadata = new HashMap<>();
	        metadata.put("location", "Kathmandu");
	        metadata.put("head", "Sajid");

	        Department dept = new Department(101, "IT", empList, metadata);

	        System.out.println("Original Department: " + dept);

	        // Modify original list and map
	        empList.get(0).getName(); // no setters = cannot change
	        empList.add(new MutableEmployee("John", 35));
	        metadata.put("budget", "10M");

	        // Try to modify returned collections
	        List<MutableEmployee> returnedEmps = dept.getEmployees();
	        returnedEmps.add(new MutableEmployee("Fake", 99)); // Won't affect original

	        Map<String, String> returnedMeta = dept.getMetadata();
	        returnedMeta.put("newKey", "newValue");

	        System.out.println("After External Modification Attempt: " + dept);
	    }

}
