package in.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.student.Entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long>{

}
