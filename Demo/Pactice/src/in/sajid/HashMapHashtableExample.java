package in.sajid;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class HashMapHashtableExample {

	public static void main(String[] args) {

		// hashtable
		Hashtable<Integer, String> ht = new Hashtable<Integer, String>();
		ht.put(101, " ajay");
		ht.put(101, "Vijay");
		ht.put(102, "Ravi");
		ht.put(103, "Rahul");

		System.out.println("Hash table: ");

		for (Map.Entry<Integer, String> m : ht.entrySet()) {
			System.out.println(m.getKey() + " " + m.getValue());

		}
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		hm.put(100, "Amit");
		hm.put(104, "Amit"); // hash map allows duplicate values
		hm.put(101, "Vijay");
		hm.put(102, "Rahul");
		System.out.println("Hash map: ");

		for (Map.Entry<Integer, String> n : hm.entrySet()) {
			System.out.println(n.getKey() + " " + n.getValue());
		}
		
		// HashMap Declaration
        LinkedHashMap<Integer, String> lhmap = new LinkedHashMap<Integer, String>();
        //Adding elements to LinkedHashMap
        lhmap.put(22, "Abey");
        lhmap.put(33, "Dawn");
        lhmap.put(1, "Sherry");
        lhmap.put(2, "Karon");
        lhmap.put(100, "Jim");

        System.out.println("Linked Hash map: ");
        for(Map.Entry<Integer, String> x : lhmap.entrySet()) {
//        	System.out.println(x.getKey() + " " + x.getValue());
        	System.out.println("Key is: "+x.getKey() + " " + "Value is: "+x.getValue());
        }
        
        //alternative approach
        System.out.println();
        // Generating a Set of entries
        Set set = lhmap.entrySet();

        // Displaying elements of LinkedHashMap
        Iterator iterator = set.iterator();
        while(iterator.hasNext()) {
           Map.Entry me = (Map.Entry)iterator.next();
           System.out.print("Key is: "+ me.getKey() + 
                   "& Value is: "+me.getValue()+"\n");
        }

	}

}
