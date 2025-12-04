package in.ashokit.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class UserStream {

	public static void main(String[] args) {
		User u1 = new User("Anushka", 25);
		User u2 = new User("Smith", 30);
		User u3 = new User("Raju", 15);
		User u4 = new User("Rani", 10);
		User u5 = new User("Charles", 35);
		User u6 = new User("Ashok", 30);

		Stream<User> stream = Stream.of(u1, u2, u3, u4, u5, u6);
		
		stream.filter(u -> u.age >= 18)
			.filter(u -> u.name.startsWith("A"))
			.forEach(u -> System.out.println(u));
		
		List<User> list = Arrays.asList(u1, u2, u3, u4, u5, u6);
		List<User> collect = list.stream().filter(u -> u.age >= 18)
			.filter(u -> u.name.startsWith("A"))
			.collect(Collectors.toList());
		System.out.println(collect);

	}

}
