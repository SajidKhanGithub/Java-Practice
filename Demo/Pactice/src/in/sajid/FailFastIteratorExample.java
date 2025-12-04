package in.sajid;

import java.util.ArrayList;
import java.util.Iterator;

public class FailFastIteratorExample {

	public static void main(String[] args) {
		//Creating an ArrayList of integers
        ArrayList<Integer> list = new ArrayList<Integer>();
         
        //Adding elements to list
        list.add(1452);
        list.add(6854);
        list.add(8741);
        
        System.out.println(list);
                 
        //Getting an Iterator from list
		
		  Iterator<Integer> it = list.iterator();
		  
		  while (it.hasNext()) { 
			  Integer integer = (Integer) it.next(); 
			  list.add(8457); //This will throw ConcurrentModificationException 
		  }
		 
	}

}
