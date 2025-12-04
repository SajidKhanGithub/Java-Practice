package in.nareshit.raghu.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageRestController {
	
	@GetMapping("/show")
	public ResponseEntity<String> showMsg() {
		String body = "WELCOME TO REST APP...";
		ResponseEntity<String> response = new ResponseEntity<String>(body, HttpStatus.OK);
		return response;
		
	}

}
