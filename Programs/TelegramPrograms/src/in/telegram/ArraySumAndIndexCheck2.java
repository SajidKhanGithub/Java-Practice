package in.telegram;

import java.util.HashMap;
import java.util.Map;

public class ArraySumAndIndexCheck2 {

	public static void main(String[] args) {
		int[] input = {3, 2, 4};
        int target = 6;
        
        findPairsWithSum(input, target);
		
	}
	
	public static void findPairsWithSum(int[] input, int target) {
        Map<Integer, Integer> numToLength = new HashMap<>();
        
        for (int num : input) {
            int complement = target - num;
            if (numToLength.containsKey(complement)) {
                System.out.println(numToLength.get(complement) + "," + numToLength.get(num));
            }
            
            numToLength.put(num, String.valueOf(num).length());
        }
    }
	
	
}
