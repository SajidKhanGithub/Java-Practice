package in.ashokit.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseRestController {
	
	@GetMapping("/course/{name}")
	public ResponseEntity<String> getCourseDetials(@PathVariable String name){
		
		System.out.println("getCourseDatils() is called");
		String msg = null;
		if("SBMS".equalsIgnoreCase(name)) {
			msg = name + " will start in 3rd week of October ";
		}else if("JRTP".equalsIgnoreCase(name)) {
			msg = name + " will start in 2nd week of October ";
		}else {
			msg = " Contact Admin for more details on " + name;
		}
		return new ResponseEntity<>(msg,HttpStatus.OK);
	}
	@GetMapping("/course/{name}/{mode}")
	public ResponseEntity<String> getCourseInfo(@PathVariable String name,@PathVariable String mode){
		
		System.out.println(name);
		System.out.println(mode);
		System.out.println("getCourseInfo() is called");
		
		String msg = null;
		if("SBMS".equalsIgnoreCase(name) && "Online".equalsIgnoreCase(mode)) {
			msg = name + " will start in 3rd week of October " +mode;
		}else if("JRTP".equalsIgnoreCase(name) && "Offline".equalsIgnoreCase(mode)) {
			msg = name + " will start in 2nd week of October ";
		}else {
			msg = " Contact Admin for more details on " + name;
		}
		return new ResponseEntity<>(msg,HttpStatus.OK);
	}

}
