package in.sajid.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;

public class RemoveDulicateElements {

	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<>(Arrays.asList(1,2,3,3,4,2,6,5,1));
		
		LinkedHashSet<Integer> lhs = new LinkedHashSet<Integer>(al);
		
		ArrayList<Integer> numbersWithoutDuplicates = new ArrayList<Integer>(lhs);
		System.out.println(numbersWithoutDuplicates);

	}

}
