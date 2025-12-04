package in.nareshit.raghu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/employee")
public class EmployeeController {
		
		// .... /data?eid=10&ename=Amc&esal=400.55
		@RequestMapping("/data")
		public String showEmpData(
				@RequestParam Integer eid,
				@RequestParam String ename,
				@RequestParam Double esal,
				Model model
				) 
		{
			model.addAttribute("eid", eid);
			model.addAttribute("ename", ename);
			model.addAttribute("esal", esal);
			return "EmpData";
		}

}
