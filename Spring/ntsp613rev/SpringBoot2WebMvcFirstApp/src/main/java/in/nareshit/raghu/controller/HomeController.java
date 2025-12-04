package in.nareshit.raghu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

	@RequestMapping("/data")
	public String showData() {
		System.out.println("FROM DATA METHOD");
		return "Data";
	}
	
	/**
	 * If we enter /delete in browser then
	 * homeController.remove() method is executed
	 * and moved to homeController.showData() method.
	 * Finally Data.jsp will be displayed. 
	 */
	
	@RequestMapping("/delete")
	public String remove() {
		System.out.println("FROM DELETE METHOD");
		return "redirect:data"; //do not provide slash
	}
}
