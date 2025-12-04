package com.nt.stream;

import java.util.ArrayList;
import java.util.List;

public class toArrayMethodExampleStream {

	public static void main(String[] args) {
		List<Integer> numberList = new ArrayList<>();
		numberList.add(10);
		numberList.add(4);
		numberList.add(2);
		numberList.add(8);
		numberList.add(1);
		numberList.add(15);
		System.out.println(numberList);
		
		Integer numberArray[] = numberList.stream().toArray(Integer[]::new);
		for(Integer i1 : numberArray) {
			System.out.print(i1 + ", ");
		}

	}

}
