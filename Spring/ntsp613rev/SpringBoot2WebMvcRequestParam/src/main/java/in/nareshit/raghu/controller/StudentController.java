package in.nareshit.raghu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StudentController {
	/*
	 *  /show?sname=__
	 * 
	 * */
	@RequestMapping("/show")
	public String showData(
			@RequestParam("sname") String name,
			Model model
			)
	{
		model.addAttribute("name", name);
		return "Data";
	}
	

}
