package in.sajid.demo;

import java.util.ArrayList;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Empty_Stream {

	public static void main(String[] args) {
		// Creates an empty stream of integers
	    IntStream numbers = IntStream.empty();
	    System.out.println(numbers.count());
	    
	    // Creating an empty Stream
        Stream<String> stream = Stream.empty();
  
        // Displaying elements in Stream
        stream.forEach(System.out::println);
        
        Stream<String> emptyStream = Stream.empty();
        assertTrue(emptyStream.findAny().isEmpty());
        
        Stream<Integer> emptyIntStream = new ArrayList<Integer>()
        		.stream();
        System.out.println(emptyIntStream);
	}

	private static void assertTrue(boolean empty) {
		// TODO Auto-generated method stub
		
	}

}
