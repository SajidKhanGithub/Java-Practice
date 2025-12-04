package in.sajid.test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import javax.management.RuntimeErrorException;

public class NthLargest {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(3, 1, 4, 1, 5, 9, 2);
        int n = 3;
        int nthLargest= numbers.stream()
        .sorted(Comparator.reverseOrder())
        .distinct()
        .limit(n)
        .skip(n-1)
        .findFirst()
        .orElseThrow(()-> new RuntimeErrorException(null, "not enough elements"));
        System.out.println("The " + n + "rd Largest Element: " + nthLargest);
	}

}
