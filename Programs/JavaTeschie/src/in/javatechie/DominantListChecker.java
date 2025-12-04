package in.javatechie;

import java.util.Arrays;
import java.util.List;

public class DominantListChecker {
	
	public static String checkDominance(List<Integer> listOfIntegers) {
		long positiveCount = listOfIntegers.stream()
		.filter(num -> num > 0).count();
		
		long negativeCount = listOfIntegers.stream()
				.filter(num -> num < 0).count();
		
		if(positiveCount > negativeCount) {
			return "Positive Dominant";
		} else if(negativeCount > positiveCount) {
			return "Negative Dominant";
		} else {
			return "Neither Dominant";
		}
	}

	public static void main(String[] args) {
		List<Integer> list1 = Arrays.asList(1,-5,-6,-8,2);
		System.out.println("List 1: "+list1+"->"+checkDominance(list1));
		
		List<Integer> list2 = Arrays.asList(7,-5,6,-8,2);
		System.out.println("List 2: "+list2+"->"+checkDominance(list2));
	}

}
