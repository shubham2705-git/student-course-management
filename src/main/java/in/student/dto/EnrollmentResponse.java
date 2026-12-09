package in.student.dto;

import java.time.Instant;
import java.time.LocalDate;

public record EnrollmentResponse(
		Long id,
		Long studentId,
		String studentName,
		String email,
		Long courseId,
		String courseCode,
		String courseName,
		LocalDate enrollmentDate,
		String status,
		Instant createdAt,
		Instant updatedAt
		) {

}
