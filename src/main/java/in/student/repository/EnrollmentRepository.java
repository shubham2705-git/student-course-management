package in.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.student.Entity.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long>{
	
}
