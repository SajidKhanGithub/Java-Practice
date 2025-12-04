package in.nareshit.raghu.controller;

import java.util.Random;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EmployeeController {
	
	@GetMapping("/showa")
	public String showA() {
		if(new Random().nextInt(10)<=10)
			throw new RuntimeException("Sample");
		return "Welcome";
	}
	
	@GetMapping("/showb")
	public String showB() {
		if(new Random().nextInt(10)<=10)
			throw new NotImplementedException("Sample");
		return "Welcome";
	}
	
	@GetMapping("/showc")
	public String showC() {
		if(new Random().nextInt(10)<=10)
			throw new UserNotFoundException("SAMPLE");
		return "Welcome";
	}

}
