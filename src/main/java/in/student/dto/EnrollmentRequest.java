package in.student.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record EnrollmentRequest(
		@NotNull(message="student id is required")
		@Positive(message="student id must be positive")
		Long StudentId,
		
		@NotNull(message="course id is required")
		@Positive(message="course must be positive")
		Long courseId
		) {

}
