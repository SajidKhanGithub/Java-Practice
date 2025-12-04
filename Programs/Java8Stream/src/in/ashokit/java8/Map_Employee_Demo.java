package in.ashokit.java8;

import java.util.stream.Stream;

public class Map_Employee_Demo {

	public static void main(String[] args) {
		
		Map_Employee e1 = new Map_Employee("John", 35, 55000.00);
		Map_Employee e2 = new Map_Employee("David", 25, 45000.00);
		Map_Employee e3 = new Map_Employee("Buttler", 35, 35000.00);
		Map_Employee e4 = new Map_Employee("Steve", 45, 65000.00);
		
		Stream<Map_Employee> stream = Stream.of(e1, e2, e3, e4);
		
		stream.filter(e -> e.salary >= 50000.00)
			  .map(e -> e.name+" - " +e.age)
			  .forEach(e -> System.out.println(e));
		/*
		  stream.filter(e -> e.salary >= 50000.00) .
		 forEach(e -> System.out.println(e.name + "-" + e.age));*/

	}

}
