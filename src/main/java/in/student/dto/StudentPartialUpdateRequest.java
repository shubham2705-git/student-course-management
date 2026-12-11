package in.student.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record StudentPartialUpdateRequest(
		@Size(min=1, max=50, message="First name should not exceed 50 characters")
		String firstName,
		
		@Size(min=1,max=50, message="Last name should not exceed 50 characters")
		String lastName,
		
		@Email(message="Email is invalid")
		@Size(max=100,message="Email should not exceed 100 characters")
		String email,
		
		@Pattern(regexp="^[0-9]{10}$",message="Phone number is invalid")
		String phone,
		
		@Size(min=1,max=10, message="Gender should be {MALE}, {FEMALE}, {OTHERS}")
		String gender,
		
		@Size(min=1,max=10, message="address is needed")
		String address,
		
		LocalDate dob
		
		) {


}
