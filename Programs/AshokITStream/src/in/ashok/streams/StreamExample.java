package in.ashok.streams;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class StreamExample {

	public static void main(String[] args) {
		
		List<Employee> empList = new ArrayList<Employee>();
		empList.add(new Employee("Ashok", 101, 10000));
		empList.add(new Employee("Satya", 102, 20000));
		empList.add(new Employee("Satish", 103, 30000));
		empList.add(new Employee("Lelin", 104, 40000));
		
		//print all the employee whose name starts with 'S'
		System.out.println("First output");
		empList.stream().filter((d) -> d.getEmpName().startsWith("S")).forEach(System.out::println);
		System.out.println();
		
		System.out.println("Second output");
		empList.stream().filter((d) -> d.getEmpName().startsWith("S")).forEach((x)->System.out.println(x.getEmpName()));
		System.out.println();
		
		List<Employee> nameList = empList.stream().filter((x) -> x.getEmpName().startsWith("S")).collect(Collectors.toList());
		System.out.println("Third output");
		System.out.println("Name starts with S are::");
		System.out.println(nameList);
		System.out.println();
		
		//get all the employee names into separate list
		List<String> l1= empList.stream().map((x)->x.getEmpName()).collect(Collectors.toList());
		System.out.println("Name List: "+l1);
		System.out.println();
		
		//program to print who is getting minimum salary
		Employee e = empList.stream().min((i1,i2)->i1.getEmpSalary()-i2.getEmpSalary()).get();
		System.out.println("Minimum sal emp is:: "+e.getEmpName()+ " and salary:: "+e.getEmpSalary());
		System.out.println();
		
		//program to print who is getting maximum salary
		Employee e1 = empList.stream().max((i1,i2)->i1.getEmpSalary()-i2.getEmpSalary()).get();
		System.out.println("Maximum sal emp is:: "+e1.getEmpName()+ " and salary:: "+e1.getEmpSalary());
		System.out.println();
		
		List<Integer> numberList = new ArrayList<Integer>();
		numberList.add(10);
		numberList.add(10);
		numberList.add(105);
		numberList.add(20);
		numberList.add(350);
		numberList.add(340);
		numberList.add(50);
		
		//remove duplicates
		List<Integer> uniqueList = numberList.stream().distinct().collect(Collectors.toList());
		System.out.println("uniqueList is "+uniqueList);
		System.out.println();
		
		//sort the elements in ascending
		System.out.println("sorted in 1st approach");
		numberList.stream().sorted().forEach(System.out::println);
		System.out.println();
		System.out.println("sorted in 2nd approach");
		numberList.stream().sorted().forEach((x)->System.out.println(x));
		System.out.println();
		System.out.println("sorted in reverse order");
		numberList.stream().sorted(Collections.reverseOrder()).forEach((x)->System.out.println(x));
	}

}
