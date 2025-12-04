package in.nareshit.raghu.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/employee")
public class EmployeeRestController {
	
	@PostMapping("/save")
	public ResponseEntity<String> saveEmployee() {
		return new ResponseEntity<String>("Employee Data Saved", HttpStatus.OK);
	}
	
	@GetMapping("/fetch")
	public ResponseEntity<String> getEmployee() {
		return new ResponseEntity<String>("All Employee Data fetched", HttpStatus.OK);
	}
	
	@DeleteMapping("/remove")
	public ResponseEntity<String> deleteEmployee() {
		return new ResponseEntity<String>("Employee Data Deleted", HttpStatus.OK);
	}
	
	@PutMapping("/modify")
	public ResponseEntity<String> updateEmployee() {
		return new ResponseEntity<String>("Employee Data updated", HttpStatus.OK);
	}

}
