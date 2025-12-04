package in.codesnippetjava;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SlidingWindowAverage_NoSublist {

	public static void main(String[] args) {
		
		 List<Integer> input = Arrays.asList(4, 8, 15, 16, 23, 42);
	        int window = 3;
	        List<Double> averages = new ArrayList<>();

	        for (int i = 0; i <= input.size() - window; i++) {
	            int sum = 0;
	            for (int j = i; j < i + window; j++) {
	                sum += input.get(j);
	            }
	            averages.add(sum / (double) window);
	        }

	        System.out.println("Averages: " + averages);
	}

}
