package in.nemad.programs;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FindBiggestSmallestNumber {

	public static void main(String[] args) {

	int numbers[] = {85, 91, 7, 98, 71, 57, 20, 38, 97, 6};
	
	// Ascending Order sorting
	List<Integer> ascList = Arrays.stream(numbers).sorted().boxed().collect(Collectors.toList());
	ascList.forEach(System.out::println);
	System.out.println("----------------------------");
	
	int[] ascArr = Arrays.stream(numbers).boxed().sorted(Comparator.naturalOrder())
            .mapToInt(Integer::intValue).toArray();
	
	for(int asc: ascArr) {
		System.out.println(asc);
	}
	System.out.println("----------------------------");
	
	int[] ascArr1 = IntStream.of(numbers).boxed().sorted((a, b) -> Integer.compare(a, b))
           .mapToInt(Integer::intValue).toArray();
	
	for(int asc1: ascArr1)
	System.out.println(asc1);
	System.out.println("----------------------------");
	
	// Descending Order sorting
	int[] descArr = Arrays.stream(numbers).boxed().sorted(Comparator.reverseOrder())
            .mapToInt(Integer::intValue).toArray();
	for(int des: descArr)
		System.out.println(des);
	
	System.out.println("------------------------");
	
	int[] descArr1 = IntStream.of(numbers).boxed().sorted((a, b) -> Integer.compare(b, a))
            .mapToInt(Integer::intValue).toArray();
	for(int des1: descArr1)
		System.out.println(des1);
	
	int smallest = numbers[0];
    int biggest = numbers[0];
   
    for(int i = 1; i < numbers.length; i++) {
            if(numbers[i] > biggest)
                    biggest = numbers[i];
            else if (numbers[i] < smallest)
                    smallest = numbers[i];      
    }
    System.out.println("Smallest Number is : " + smallest);
    System.out.println("Largest Number is : " + biggest);
	}

}
