package in.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.student.Entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{
	boolean existsByEmail(String email);
	
}
