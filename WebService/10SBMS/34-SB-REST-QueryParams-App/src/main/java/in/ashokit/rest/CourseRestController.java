package in.ashokit.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseRestController {
	
	@GetMapping("/course")
	public ResponseEntity<String> getCourseDetails(@RequestParam("courseName") String name){
		String msg = null;
		if("SBMS".equals(name)) {
			msg = name + " will start in october 3rd week ";
		}else if("JRTP".equals(name)) {
			msg = name + " will start in october 2nd week ";
		}else {
			msg =  " please contact Admin for other details " + name ;
		}
		return new ResponseEntity<>(msg,HttpStatus.OK);
	}

}
