package in.student.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.student.dto.StudentRequest;
import in.student.dto.StudentResponse;
import in.student.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/students")
public class StudentController {
	
	private final StudentService studentService;
	
	@PostMapping("/register")
	public StudentResponse registerStudents(@Valid @RequestBody StudentRequest request) {
		return studentService.registerStudent(request);
	}
}
