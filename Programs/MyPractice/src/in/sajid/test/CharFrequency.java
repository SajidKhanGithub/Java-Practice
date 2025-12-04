package in.sajid.test;

import java.util.HashMap;
import java.util.Map;

public class CharFrequency {

	public static void main(String[] args) {
		String input = "Hhello";
		
		Map<Character, Integer> map = new HashMap<>();
		char[] charArray = input.toCharArray();
		
		for(char ch : charArray) {
			if(!map.containsKey(ch)) {
				map.put(ch, 1);
			}else {
				Integer value = map.get(ch);
				map.put(ch, value+1);
			}
		}
		System.out.println(map);
	}

}
