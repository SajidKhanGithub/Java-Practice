package in.ashokit.java8;

import java.util.function.BiFunction;
import java.util.function.Function;

public class FunctionDemo {

	public static void main(String[] args) {
		Function<String, Integer> f = (name) -> name.length();
		
		System.out.println(f.apply("Sajid"));
		System.out.println(f.apply("Odisha"));
		System.out.println(f.apply("ITER"));
		
		BiFunction<Integer, Integer, Integer> bf = (a,b) -> (a+b);
		Integer sum = bf.apply(3, 9);
		System.out.println(sum);
	}

}
