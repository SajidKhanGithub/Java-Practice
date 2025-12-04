package in.ashokit.java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class PredicatePersonsDemo {

	public static void main(String[] args) {
		
		Person p1 = new Person("Sajid", 20);
		Person p2 = new Person("Wajid", 15);
		Person p3 = new Person("Majid", 35);
		Person p4 = new Person("Rahil", 45);
		
		List<Person> plist = Arrays.asList(p1,p2,p3,p4);
		
		Predicate<Person> predicate = p -> p.age >= 18;
		
		for(Person person : plist) {
			if(predicate.test(person)) {
				System.out.println(person.name);
			}
		}

	}

}
