package in.student.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import in.student.Entity.Student;
import in.student.dto.PageResponse;
import in.student.dto.StudentPartialUpdateRequest;
import in.student.dto.StudentRequest;
import in.student.dto.StudentResponse;
import in.student.dto.StudentUpdateRequest;
import in.student.enums.Gender;
import in.student.exception.DuplicateEmailException;
import in.student.exception.GenderTypeException;
import in.student.exception.OperationNotSupportedException;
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
				
		public PageResponse<StudentResponse> getAllStudents( Integer pageno,  Integer size){
			if(pageno < 0 || size <= 4) {
				throw new IllegalArgumentException("page number and size of the page must be positive ans size should be greater than 4");
			}
			
			Pageable p = PageRequest.of(pageno, size);
			Page<Student> pages = studentRepository.findAll(p);
			List<StudentResponse> responses = new ArrayList<>();
			for(Student s : pages) {
				responses.add(mapToResponse(s));
			}
			return new PageResponse<>(
					responses,
					pages.isEmpty(),
					pages.isFirst(),
					pages.isLast(),
					pages.getNumberOfElements(),
					pages.getTotalElements(),
					pages.getTotalPages()
					);		
		}
		
		public StudentResponse updateStudentPartially(Long id, StudentPartialUpdateRequest request) {
			String email = request.email();
			if(email != null && email.toLowerCase().trim().length() > 0) {
				throw new OperationNotSupportedException("Email updation is not supported");
			}
			String phone = request.phone();
			if(phone != null && phone.toLowerCase().length() > 0) {
				throw new OperationNotSupportedException("Phone updation is not supported");
			}
			
			Student student = studentRepository.findById(id).orElseThrow(()->
			new ResourceNotFoundException("Student not found with id : "+id));
			String firstName = request.firstName();
			if(firstName != null && firstName.trim().length() > 0) {
				student.setFirstName(firstName);
			}
			String lastName = request.lastName();
			if(lastName != null && lastName.trim().length() > 0) {
				student.setLastName(lastName);
			}
			String gender = request.gender();
			if(gender != null) {
				if(gender.trim().toLowerCase().equals("male")) {
					student.setGender(Gender.MALE);
				}
				else if(gender.trim().toLowerCase().equals("female")) {
					student.setGender(Gender.FEMALE);
				}
				else if(gender.trim().toLowerCase().equals("others")) {
					student.setGender(Gender.OTHERS);
				}
				else {
					throw new GenderTypeException("Gender should be \"MALE\", \"FEMALE\" or \"OTHERS\"");
				}
			}
			LocalDate dob = request.dob();
			if(dob != null) {
				student.setDob(dob);
			}
			String address = request.address();
			if(address != null && address.trim().length() > 0) {
				student.setAddress(address);
			}
			return mapToResponse(student);
			
		}
		
		public StudentResponse getStudentById(Long id) {
			Student student = studentRepository.findById(id).orElseThrow(()->
			new ResourceNotFoundException("Student not found with id : "+id));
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
					student.getPhone(),
					student.getAddress(),
					student.getGender().name(),
					student.getDob(),
					student.getCreatedAt(),
					student.getUpdatedAt()
					);
	}
	
}
