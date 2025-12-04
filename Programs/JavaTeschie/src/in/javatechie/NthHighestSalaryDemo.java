package in.javatechie;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class NthHighestSalaryDemo {

	public static void main(String[] args) {
		
		Map<String, Integer> map1 = new HashMap<>();
        map1.put("anil", 1000);
        map1.put("bhavna", 1300);
        map1.put("micael", 1500);
        map1.put("tom", 1600);//output
        map1.put("ankit", 1200);
        map1.put("daniel", 1700);
        map1.put("james", 1400);
        
//        Map.Entry<String, Integer> entry = map1.entrySet().stream()
//        .sorted(Collections.reverseOrder(Entry.comparingByValue()))
//        .collect(Collectors.toList())
//        .get(1);
//        
//        System.out.println(entry);
      
       
       System.out.println(getNthHighestSalary(2, map1));

        
        Map<String, Integer> map2 = new HashMap<>();
        map2.put("anil", 1000);
        map2.put("ankit", 1200);
        map2.put("bhavna", 1200);
        map2.put("james", 1200);
        map2.put("micael", 1000);
        map2.put("tom", 1300);
        map2.put("daniel", 1300);
        
        System.out.println(getDynamicNthHighestSalary(2, map2));
        
//        Map.Entry<Integer, List<String>> salaryResult = map2.entrySet().stream()
//        .collect(Collectors.groupingBy(Map.Entry::getValue,
//        		Collectors.mapping(Map.Entry::getKey, Collectors.toList())))
//        .entrySet().stream()
//        .sorted(Collections.reverseOrder(Map.Entry.comparingByKey()))
//        .collect(Collectors.toList()).get(1);
//        
//        System.out.println(salaryResult);
        

	}

	private static Map.Entry<String, Integer> getNthHighestSalary(int j, Map<String, Integer> map1) {
		// TODO Auto-generated method stub
		return map1.entrySet().stream()
                .sorted(Collections.reverseOrder(Map.Entry.comparingByValue()))
                .collect(Collectors.toList())
                .get(j - 1);
	}

	private static Map.Entry<Integer, List<String>> getDynamicNthHighestSalary(int i, Map<String, Integer> map2) {
		// TODO Auto-generated method stub
		return map2.entrySet()
                .stream()
                .collect(Collectors.groupingBy(Map.Entry::getValue,
                        Collectors.mapping(Map.Entry::getKey, Collectors.toList())
                ))
                .entrySet()
                .stream()
                .sorted(Collections.reverseOrder(Map.Entry.comparingByKey()))
                .collect(Collectors.toList())
                .get(i - 1);
	}

}
