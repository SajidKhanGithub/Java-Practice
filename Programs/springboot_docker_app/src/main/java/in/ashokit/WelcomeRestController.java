package in.ashokit;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeRestController {
	
	@GetMapping("/get")
	public String getmapping() {
		return "Welcome to AshokIt...!!!";
	}

}
