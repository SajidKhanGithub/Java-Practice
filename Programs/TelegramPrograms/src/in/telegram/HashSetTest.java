package in.telegram;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class HashSetTest {

	public static void main(String[] args) {
		
		HashSet<String> hs = new LinkedHashSet<>();
		hs.add("Abcd");
		hs.add("efg");
		hs.add("abcd");
		String s = new String("Abcd");
		hs.add(s);
		hs.add("Abcdefg");
		System.out.println(hs);

	}

}
