package in.student.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import in.student.Entity.Student;
import in.student.dto.StudentResponse;

public interface StudentRepository extends JpaRepository<Student, Long>{
	boolean existsByEmail(String email);

	
	@Query("""
			select s from Student s 
			where lower(s.firstName) like lower(concat('%',:name,'%'))
			or lower(s.lastName) like lower(concat('%',:name,'%'))""")
	List<Student> searchByName(@Param("name")String name);
//	
//	@Query("select s from Student s where lower(s.email)=lower(:email)")
//	Optional<StudentResponse> searchByEmail(@Param("email") String email);
	
	
}
