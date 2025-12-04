package in.codesnippetjava;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MajorMinorList {

	public static void main(String[] args) {
		List<User> list = Arrays.asList(
				new User(1, "Alice", 15),
				new User(2, "Bob", 21),
				new User(3, "Charlie", 17),
				new User(4, "David", 32)
				);
		Map<Boolean, List<User>> collect = list.stream()
		.collect(Collectors.partitioningBy(
				user -> user.getAge()>18
				));
		System.out.println(collect);
		
		List<User> collect1 = list.stream()
				.filter(a->a.getAge()>18).collect(Collectors.toList());
		
		System.out.println(collect1);
	}

}
