package com.nt.set;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class SortingHashMapInJava8 {

	public static void main(String[] args) {
		Map<String, Integer> map=new HashMap<>();
		
		map.put("clothes", 200);
		map.put("transportation", 300);
		map.put("grocery", 500);
		map.put("rent", 700);
		map.put("cell", 300);
		map.put("broadband", 600);
		map.put("electricity", 300);
		map.put("electricity", 300); //Duplicate
		
		//sorting by keys
		LinkedHashMap<String, Integer> sortedMapByKeys
		= map.entrySet().stream().sorted(Map.Entry.comparingByKey())
		.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
				(o,n) ->o,LinkedHashMap::new));
		System.out.println(sortedMapByKeys);
		
		//sorting by values
		LinkedHashMap<String, Integer> sortedMapByValues
		= map.entrySet().stream().sorted(Map.Entry.comparingByValue())
		.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
				(o,n) ->o,LinkedHashMap::new));
		System.out.println(sortedMapByValues);
		
		//Reversed order
		/*
		 * LinkedHashMap<String, Integer> sortedMapByValuesReversed =
		 * map.entrySet().stream().sorted(Map.Entry.comparingByValue().reversed())
		 * .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (o,n)
		 * ->o,LinkedHashMap::new));
		 */
		
		//Using CustomComparator in comparingByKey
		LinkedHashMap<String, Integer> sortedMapByKeysUsingComparator = map.entrySet().stream()
				.sorted(Map.Entry.<String, Integer>comparingByKey((m1, m2)-> m2.compareTo(m1)))
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (o, n) -> o, LinkedHashMap::new));
		System.out.println("Comparator Revesed With Keys: "+sortedMapByKeysUsingComparator);
		
		System.out.println("SortedKeys: "+sortedMapByKeys);
		System.out.println("SortedValues: "+sortedMapByValues);

	}

}
