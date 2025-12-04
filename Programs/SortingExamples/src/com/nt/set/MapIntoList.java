package com.nt.set;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapIntoList {
	
	public static List<Map<String, Integer>> setData() {
		List<Map<String, Integer>> listMap = new ArrayList<>(); 
		Map<String, Integer> map = new HashMap<>();
		map.put("A", 34);
		map.put("D", 90); 
		map.put("B", 12); 
		map.put("C", 91); 
		listMap.add(map);

		return listMap;

		}
	public static void main(String[] args) {
//		MapIntoList.setData().forEach(System.out::println);
		List<Map<String,Integer>> data = MapIntoList.setData();
		System.out.println(data);
	}

}
