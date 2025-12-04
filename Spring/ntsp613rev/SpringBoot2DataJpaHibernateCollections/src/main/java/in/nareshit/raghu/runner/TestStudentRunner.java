package in.nareshit.raghu.runner;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.nareshit.raghu.model.Student;
import in.nareshit.raghu.repo.StudentRepository;

@Component
public class TestStudentRunner implements CommandLineRunner {
	
	@Autowired
	private StudentRepository repo;
	@Override
	public void run(String... args) throws Exception {
		Student s = new Student();
		
		s.setStdId(9);
		s.setStdName("A");
		s.setStdFee(3.3);
		
		s.setMarks(Arrays.asList(65,99,99)); 
		repo.save(s); 

	}

}
