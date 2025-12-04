package in.ashokit.java8;

import java.util.function.Predicate;

public class PredicateDemo2 {
	public static void main(String[] args) {
		
		String[] names = {"Anjali", "Arpita", "Manoj", "Aditya"};
		
//		Predicate<String> p = name -> name.startsWith("A");
		Predicate<String> p = name -> name.charAt(0) == 'A';
		
		for(String name : names) {
			if(p.test(name)) {
				System.out.println(name);
			}
		}
	}

}
