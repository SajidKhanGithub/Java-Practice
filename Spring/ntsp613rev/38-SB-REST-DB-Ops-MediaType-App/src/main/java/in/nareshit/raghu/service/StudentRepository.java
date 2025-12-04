package in.nareshit.raghu.service;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.nareshit.raghu.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
	
	public List<Student> findBySageGreaterThanEqual(Integer age);

}
