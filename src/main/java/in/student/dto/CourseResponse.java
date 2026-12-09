package in.student.dto;

import java.time.Instant;

public record CourseResponse(
		String courseCode,
		String courseName,
		Integer durationInMonths,
		String description,
		Integer maxStudents,
		String status,
		Instant createdAt,
		Instant updatedAt
		) {

}
