package in.string;

import java.util.Date;

public class EmployeeTest {
	
	public static void main(String[] args) {
        Date date = new Date();
        Employee emp = new Employee(1, "Sajid", date);

        System.out.println("Before changing date: " + emp);

        // Trying to modify original date object
        date.setTime(0);
        System.out.println("After external date modified: " + emp);

        // Trying to modify internal date via getter
        emp.getJoiningDate().setTime(0);
        System.out.println("After trying to modify via getter: " + emp);
    }

}
