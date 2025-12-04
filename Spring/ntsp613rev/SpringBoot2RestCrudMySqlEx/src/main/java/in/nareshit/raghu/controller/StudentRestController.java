package in.nareshit.raghu.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.nareshit.raghu.model.Student;
import in.nareshit.raghu.service.IStudentService;

@RestController
@RequestMapping("/student")
public class StudentRestController {

	private Logger log = LoggerFactory.getLogger(StudentRestController.class);

	@Autowired
	private IStudentService service;

	/**
	 * 1. Read JSON(Student) and convert to Object Format Store data in Database.
	 * Return one Message.
	 */
	@PostMapping("/save")
	public ResponseEntity<String> saveStudent(@RequestBody Student student) {
		// taking json data and converting to student obj
		log.info("Entered into method with Student data to save");
		ResponseEntity<String> resp = null;
		try {
			// student obj we are trying to store in DB by using service
			log.info("About to call save Operation");

			Integer id = service.saveStudent(student);
			log.debug("Student saved with id " + id);

			String body = "Student '" + id + "' created";
			resp = new ResponseEntity<String>(body, HttpStatus.CREATED); // 201
			log.info("Sucess response constructed");
		} catch (Exception e) {
			log.error("Unable to save student : problem is :" + e.getMessage());
			resp = new ResponseEntity<String>("Unable to create Student", HttpStatus.INTERNAL_SERVER_ERROR); // 500
			e.printStackTrace();
		}
		log.info("About to Exist save method with Response");
		return resp;
	}

	/**
	 * 2. Fetch all rows from database using Service Sort data using name, return as
	 * JSON, else String message no data found.
	 * 
	 */
	@GetMapping("/all")
	public ResponseEntity<?> getAllStudents() {
		ResponseEntity<?> resp = null;
		try {
			List<Student> list = service.getAllStudents();
			if (list != null && !list.isEmpty()) {
				list.sort((s1, s2) -> s1.getName().compareTo(s2.getName()));
				/* JDK 1.8
				list = list.stream()
						.sorted((s1,s2)->s1.getName().compareTo(s2.getName()))
						.collect(Collectors.toList());
				*/
				resp = new ResponseEntity<List<Student>>(list, HttpStatus.OK);
			} else {
				resp = new ResponseEntity<String>("No Students Found", HttpStatus.OK);
			}
		} catch (Exception e) {
			resp = new ResponseEntity<String>("Unable to create Students", HttpStatus.INTERNAL_SERVER_ERROR); // 500
			e.printStackTrace();
		}
		return resp;
	}

	/***
	 * 3. Get one student object based on ID (PathVariable). If Object exist then
	 * return Student object else provide message(String).
	 */
	@GetMapping("/one/{id}")
	public ResponseEntity<?> getOne(@PathVariable Integer id) {
		ResponseEntity<?> resp = null;
		try {
			Optional<Student> opt = service.getOneStudent(id);
			if (opt.isPresent()) {
				resp = new ResponseEntity<Student>(opt.get(), HttpStatus.OK);
			} else {
				resp = new ResponseEntity<String>("Student '" + id + "' not exist", HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			resp = new ResponseEntity<String>("Unable to process student fetch", HttpStatus.INTERNAL_SERVER_ERROR);
			e.printStackTrace();
		}
		return resp;
	}

	/*
	 * 4. delete one row based on id (PathVariable)
	 * First check given row exist or not
	 * if exist then call delete operation
	 * else return NO RECORD MESSAGE 
	 */
	@DeleteMapping("/remove/{id}")
	public ResponseEntity<String> removeStudent(@PathVariable Integer id) {
		ResponseEntity<String> resp = null;
		try {
			boolean exist = service.isStudentExist(id);
			if (exist) {
				service.deleteStudent(id);
				resp = new ResponseEntity<String>("Student '" + id + "' deleted", HttpStatus.OK);
			} else {
				resp = new ResponseEntity<String>("Student '" + id + "' not exist", HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			resp = new ResponseEntity<String>("Unable to delete", HttpStatus.INTERNAL_SERVER_ERROR);
			e.printStackTrace();
		}
		return resp;
	}

}
