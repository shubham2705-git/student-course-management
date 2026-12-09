package in.student.service;

import org.springframework.stereotype.Service;

import in.student.Entity.Student;
import in.student.dto.StudentRequest;
import in.student.dto.StudentResponse;
import in.student.enums.Gender;
import in.student.exception.DuplicateEmailException;
import in.student.exception.GenderTypeException;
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
