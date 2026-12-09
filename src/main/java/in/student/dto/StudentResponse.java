package in.student.dto;

import java.time.Instant;
import java.time.LocalDate;

public record StudentResponse(
		Long id,
		String name,
		String email,
		String phone,
		String address,
		String gender,
		LocalDate dob,
		Instant createdAt,
		Instant updatedAt
		) {

}
