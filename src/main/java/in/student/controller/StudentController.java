package in.student.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.http.HttpStatus;

import in.student.dto.PageResponse;
import in.student.dto.StudentPartialUpdateRequest;
import in.student.dto.StudentRequest;
import in.student.dto.StudentResponse;
import in.student.dto.StudentUpdateRequest;
import in.student.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/students")
public class StudentController {
	
	private final StudentService studentService;
	
	@ResponseStatus(HttpStatus.CREATED)
	@PostMapping
	public StudentResponse registerStudents(@Valid @RequestBody StudentRequest request) {
		return studentService.registerStudent(request);
	}
	
	@GetMapping
	public PageResponse<StudentResponse> getAllStudents(@RequestParam(defaultValue = "0") Integer pageno, @RequestParam(defaultValue = "10") Integer size) {
		return studentService.getAllStudents(pageno, size);
	}
	
	@ResponseStatus(HttpStatus.OK)
	@GetMapping("{id}")
	public StudentResponse getStudentById(@PathVariable Long id) {
		return studentService.getStudentById(id);
	}
	@PutMapping("/{id}")
	public StudentResponse updateStudentById(@PathVariable Long id, @Valid @RequestBody StudentUpdateRequest request) {
		return studentService.updateStudent(id, request);
	}
//	@ResponseStatus(HttpStatus.NO_CONTENT)
	@DeleteMapping("/{id}")
	public String deleteStudent(@PathVariable Long id) {
		return studentService.deleteStudent(id);
	}
	
	@ResponseStatus(HttpStatus.ACCEPTED)
	@PatchMapping("/{id}")
	public StudentResponse updateStudentPartially(@PathVariable Long id, @RequestBody @Valid StudentPartialUpdateRequest request) {
		return studentService.updateStudentPartially(id, request);
	}
	@GetMapping("/search")
	public List<StudentResponse> searchStudentByName(@RequestParam String name){
		return studentService.searchStudentByName(name);
	}
	@GetMapping("/email")
	public List<StudentResponse> getStudentByEmail(@RequestParam String email){
		return studentService.searchStudentByName(email);
	}
	
	
	
	
	
	
	
}
