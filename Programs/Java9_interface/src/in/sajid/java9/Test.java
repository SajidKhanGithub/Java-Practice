package in.sajid.java9;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test {
	
/*	Input:
["apple", "banana", "cherry"]
Output:
{apple=5, banana=6, cherry=6} */

	public static void main(String[] args) {
		List<String> list = Arrays.asList("apple", "banana", "cherry");
		list.stream().collect(Collectors.toMap(n ->, null))
	}

}
