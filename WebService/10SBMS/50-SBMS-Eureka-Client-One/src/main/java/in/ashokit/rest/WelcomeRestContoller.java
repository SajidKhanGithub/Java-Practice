package in.ashokit.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeRestContoller {
	
	@GetMapping("/welcome")
	public String getWelcomeMsg() {
		return "Welcome to AshokIT";
	}
}
