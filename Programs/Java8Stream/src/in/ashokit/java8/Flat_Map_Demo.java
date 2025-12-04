package in.ashokit.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Flat_Map_Demo {

	public static void main(String[] args) {
		
		List<String> javacourses = Arrays.asList("core java", "adv java", "springboot");

		List<String> uicourses = Arrays.asList("html", "css", "bs", "js");
		List<List<String>> courses=Arrays.asList(javacourses,uicourses);
		Stream<String> fstr = courses.stream().flatMap(i -> i.stream());
		fstr.forEach(x -> System.out.println(x));
//		fstr.forEach(System.out::println);

	}

}
