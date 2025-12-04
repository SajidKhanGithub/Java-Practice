package in.nareshit.raghu.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import in.nareshit.raghu.entity.Student;
import in.nareshit.raghu.service.StudentRepository;

@RestController
public class StudentRestController {
	
	@Autowired
	private StudentRepository repo;
	
	@PostMapping(value="/add-student",
			consumes= {"application/xml","application/json"}
	)
	public ResponseEntity<String> addStudent(@RequestBody Student student){
		String msg=null;
		Student save = repo.save(student);
		if(save.getSid()!=null) {
			msg="Student saved...";
		} else {
			msg="Failed to save";
		}
		return new ResponseEntity<>(msg, HttpStatus.CREATED);
	}
	
	@GetMapping(value= "/student/{sid}",
			produces= {"application/xml","application/json"}
	)
	public ResponseEntity<Student> getStudentById(@PathVariable Integer sid){
		Optional<Student> findById = repo.findById(sid);
		if(findById.isPresent()) {
			Student student = findById.get();
			return new ResponseEntity<>(student, HttpStatus.OK);
		}else {
			return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value= "/student",
			produces= {"application/xml","application/json"}
	)
	public ResponseEntity<List<Student>> getStudentByAge(@RequestParam Integer age){
		List<Student> students = repo.findBySageGreaterThanEqual(age);
		return new ResponseEntity<>(students, HttpStatus.OK);
	}

}
