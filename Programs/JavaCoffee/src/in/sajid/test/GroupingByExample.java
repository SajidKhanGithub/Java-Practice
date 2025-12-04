package in.sajid.test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class GroupingByExample {

	public static void main(String[] args) {
		
		List<EmployeeGroupBy> employees = Arrays.asList(
				new EmployeeGroupBy("HR", "Alice"),
				new EmployeeGroupBy("Finance", "Bob"),
				new EmployeeGroupBy("HR", "Charlie"),
				new EmployeeGroupBy("Finance", "David")
				);

			Map<String, List<EmployeeGroupBy>> groupedByDept = 
					employees.stream().collect(Collectors
					.groupingBy(EmployeeGroupBy::getDepartment));
			System.out.println(groupedByDept);
			
			//grouping with counting
			Map<String, Long> deptCount = employees.stream().collect(Collectors
					.groupingBy(EmployeeGroupBy::getDepartment,
							Collectors.counting()));
			System.out.println(deptCount);
			
			//grouping and mapping another property
			Map<String, List<String>> deptNames=employees.stream().collect(Collectors
					.groupingBy(EmployeeGroupBy::getDepartment,
							Collectors.mapping(e -> e.name,
									Collectors.toList())));
			System.out.println(deptNames);
			
			//grouping with custom map
			TreeMap<String, Set<String>> groupedNames = employees.stream().collect(Collectors
					.groupingBy(EmployeeGroupBy::getDepartment,
							TreeMap::new,
							Collectors.mapping(e -> e.name,
									Collectors.toSet())));
			System.out.println(groupedNames);
			
			//multilevel grouping
			Map<String, Map<String, List<EmployeeGroupBy>>> multiLevelGroup = 
					employees.stream().collect(Collectors
					.groupingBy(EmployeeGroupBy::getDepartment,
							Collectors.groupingBy(e -> e.name.startsWith("A")?"A-Group":"Others")));
			System.out.println(multiLevelGroup);
	}

}
