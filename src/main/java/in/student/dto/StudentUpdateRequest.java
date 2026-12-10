package in.student.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record StudentUpdateRequest(
		@NotBlank(message="First name cannot be empty") // NotBlank = Not null along will not blank (no space)
		@Size(max=50, message="First name should not exceed 50 characters")
		String firstName,
		
		@Size(max=50, message="Last name should not exceed 50 characters")
		String lastName,
		
		@NotBlank(message="gender is required")
		@Size(max=10, message="Gender should be {MALE}, {FEMALE}, {OTHERS}")
		String gender,
		
		@NotBlank(message="Address is required")
		String address,
		
		@NotNull(message="Date of Birth is required")
		LocalDate dob
		) {

}
