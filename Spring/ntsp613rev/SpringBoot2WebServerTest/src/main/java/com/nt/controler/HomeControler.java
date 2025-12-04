package com.nt.controler;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeControler {
	
	@RequestMapping("/welcome")
	public String showPage() {
		return "Home";
	}

}
