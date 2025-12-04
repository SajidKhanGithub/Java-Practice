package in.codedecode.demo;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapTraverse {

	public static void main(String[] args) {
		
		HashMap<Integer, String> companies = new HashMap<Integer, String>();
		companies.put(1, "CitiBank");
		companies.put(2, "Wells fargo");
		companies.put(3, "Amazon");
		companies.put(4, "Infosys");
		
		System.out.println("-------------------------------");
		System.out.println("Iterating or looping map using Java 5 for each loop");
		for(Integer key :companies.keySet()) {
			System.out.println("-------------------------------");
			System.out.println("Key: "+ key + " value: "+companies.get(key));
		}
		
		
		System.out.println("-------------------------------");
		System.out.println("Iterating Map in Java using KeySet Iterator");
		Set<Integer> keySet = companies.keySet();
		Iterator<Integer> keySetIterator = keySet.iterator();
		while(keySetIterator.hasNext()) {
			System.out.println("----------------------");
			Integer key1 = keySetIterator.next();
			System.out.println("Key: "+ key1 + " value: "+companies.get(key1));
		}
		
		System.out.println("-------------------------------");
		System.out.println("Looping HashMap in Java using EntrySet and Java 5 for loop");
		Set<Map.Entry<Integer, String>> entrySet = companies.entrySet();
		for(Entry<Integer, String> entry:entrySet) {
			System.out.println("-----------------------------");
			System.out.println("Key: "+ entry.getKey() + " Value: "+ entry.getValue());
		}
		
		System.out.println("-------------------------------");
		System.out.println("Iterating HashMap in Java using EntrySet and Java Iterator");
		Set<Map.Entry<Integer, String>> entrySet1 = companies.entrySet();
		Iterator<Entry<Integer, String>> entrySetIterator = entrySet1.iterator();
		while(entrySetIterator.hasNext()) {
			System.out.println("-------------------------------");
			Entry entry = entrySetIterator.next();
			System.out.println("Key: "+ entry.getKey() + " Value: "+ entry.getValue()); 
		}
	}

}
