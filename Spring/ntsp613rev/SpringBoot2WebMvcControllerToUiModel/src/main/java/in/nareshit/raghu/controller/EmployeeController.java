package in.nareshit.raghu.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import in.nareshit.raghu.model.Employee;

@Controller
public class EmployeeController {
	
	@RequestMapping("/show")
	public String showData(Model model) {
		
	/*	// displaying primitive data
		model.addAttribute("eid", 10);
		model.addAttribute("ename", "ABC");
		model.addAttribute("esal", 250.50); */
		
/*		Employee emp = new Employee(101, "Sam", 525.35);
		model.addAttribute("ob", emp); */
		
		List<Employee> list = List.of(
															new Employee(101, "A", 100.24),
															new Employee(102, "D", 5.3),
															new Employee(103, "C", 8.3),
															new Employee(104, "B", 2.3)
															);
		model.addAttribute("emps", list);
		
		return "Result";
	}

}
