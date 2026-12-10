package in.student.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;

import in.student.Entity.Student;
import in.student.dto.StudentRequest;
import in.student.dto.StudentResponse;
import in.student.dto.StudentUpdateRequest;
import in.student.enums.Gender;
import in.student.exception.DuplicateEmailException;
import in.student.exception.GenderTypeException;
import in.student.exception.ResourceNotFoundException;
import in.student.repository.StudentRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentService {
	
	private final StudentRepository studentRepository;
	
	public StudentResponse registerStudent(StudentRequest request) {
		String email = request.email().trim().toLowerCase();
		if(studentRepository.existsByEmail(email)) {
			throw new DuplicateEmailException("Student already exists with email "+email);
		}
		Student student = new Student();
		student.setFirstName(request.firstName().trim());
		student.setLastName(request.lastName().trim());
		student.setEmail(email);
		student.setPhone(request.phone().trim());
		String gender = request.gender().trim().toLowerCase();
		if(gender.equals("male")) {
			student.setGender(Gender.MALE);
		}
		else if(gender.equals("female")) {
			student.setGender(Gender.FEMALE);
		}
		else if(gender.equals("others")) {
			student.setGender(Gender.OTHERS);
		}
		else {
			throw new GenderTypeException("Gender should be \"MALE\", \"FEMALE\" or \"OTHERS\"");
		}
		student.setDob(request.dob());
		student.setAddress(request.address());
		Student savedStudent = studentRepository.save(student);
		return mapToResponse(savedStudent);
	}
				
		public Page<Student> getAllStudents( Integer pageno,  Integer size){
			Pageable p = PageRequest.of(pageno, size);
			Page<Student> pages = studentRepository.findAll(p);
			return pages;
		}
		
		public StudentResponse getStudentById(Long studentId) {
			Student student = studentRepository.findById(studentId).orElseThrow(()->
			new ResourceNotFoundException("Student not found with id : "+studentId));
			return mapToResponse(student);
		}
		
		public StudentResponse updateStudent(Long studentId, StudentUpdateRequest request) {
			Student student = studentRepository.findById(studentId).orElseThrow(()->
			new ResourceNotFoundException("Student not found with id : "+studentId));
			student.setFirstName(request.firstName().trim());
			student.setLastName(request.lastName().trim());
			student.setAddress(request.address().trim());
			student.setDob(request.dob());
			String gender = request.gender().trim().toLowerCase();
			if(gender.equals("male")) {
				student.setGender(Gender.MALE);
			}
			else if(gender.equals("female")) {
				student.setGender(Gender.FEMALE);
			}
			else if(gender.equals("others")) {
				student.setGender(Gender.OTHERS);
			}
			else {
				throw new GenderTypeException("Gender should be \"MALE\", \"FEMALE\" or \"OTHERS\"");
			}
			return mapToResponse(studentRepository.save(student));
		}
	//	public boolean validateGender()
		public String deleteStudent(Long id) {
			Student student = studentRepository.findById(id).orElseThrow(()->
			new ResourceNotFoundException("Student not found with id : "+id));
			studentRepository.delete(student);
			return "Student deleted successfully with id: "+id;
		}
		
		private StudentResponse mapToResponse(Student student) {
			return new StudentResponse(
					student.getId(),
					student.getFirstName()+" "+student.getLastName(),
					student.getEmail(),
					student.getAddress(),
					student.getPhone(),
					student.getGender().name(),
					student.getDob(),
					student.getCreatedAt(),
					student.getUpdatedAt()
					);
	}
	
}
