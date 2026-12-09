package in.student.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record StudentRequest(
		@NotBlank(message="First name cannot be empty") //Not null along will not blank (no space)
		@Size(max=50, message="First name should not exceed 50 characters")
		String firstName,
		
		@Size(max=50, message="Last name should not exceed 50 characters")
		String lastName,
		
		@NotBlank(message="Email is required")
		@Email(message="Email is invalid")
		@Size(max=100,message="Email should not exceed 100 characters")
		String email,
		
		@NotBlank(message="phone number is required")
		@Pattern(regexp="^[0-9]{10}$",message="Phone number is invalid")
		String phone,
		
		@NotBlank(message="gender is required")
		@Size(max=10, message="Gender should be {MALE}, {FEMALE}, {OTHERS}")
		String gender,
		
		@NotBlank(message="Address is required")
		String address,
		
		@NotNull(message="Date of Birth is required")
		LocalDate dob
		) {

}
