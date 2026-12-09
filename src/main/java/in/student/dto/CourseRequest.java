package in.student.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record CourseRequest(
		@NotBlank(message="Course name is required") //Not null along will not blank (no space)
		@Size(max=40, message="Course name should not exceed 50 characters")
		String courseName,
		
		@NotBlank(message="course is required")
		@Size(max=30, message="course code should not exceed 30 characters")
		String courseCode,
		
		@NotNull(message="Duration is required")
		@Positive(message="Duration must be positive number")
		Integer durationInMonths,
		
		@Size(max=500, message="Description must not exceed 500 characters")
		String description,
		
		@NotNull(message="Fess is required")
		@PositiveOrZero(message="Fees cannot be negative")
		Double fees,
		
		@NotNull(message="max student is required")
		@PositiveOrZero(message="max students must not be negative")
		Integer maxStudents
		
		) {
	
}
