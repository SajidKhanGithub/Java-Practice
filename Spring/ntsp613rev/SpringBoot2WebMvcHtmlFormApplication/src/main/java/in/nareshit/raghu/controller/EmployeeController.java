package in.nareshit.raghu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import in.nareshit.raghu.model.Employee;

@Controller
@RequestMapping("/employee")
public class EmployeeController {
	
	/**
	 * To see Register page on browser,
	 * Enter URL like /employee/reg
	 * then WEB MVC will display EmpReg.jsp page
	 */
	@RequestMapping("/reg")
	public String showRegPage() {
		return "EmpReg";
	}
	
	/**
	 * On click submit Req URL is: 
	 * /employee/save with type POST 
	 * Read Form Object using ModelAttribute
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public String readData(
			//@ModelAttribute ("employee")Employee emp,
			@ModelAttribute Employee emp,
			Model model
			) 
	{
		System.out.println(emp);
		model.addAttribute("emp", emp);
		return "Data";
	}
	

}
