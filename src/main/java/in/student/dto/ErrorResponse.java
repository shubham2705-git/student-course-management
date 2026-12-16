package in.student.dto;

import java.time.Instant;

import org.springframework.http.HttpStatus;

import jakarta.servlet.http.HttpServletRequest;

public record ErrorResponse(
		Instant timestamp,
		Integer status,
		String error,
		String message,
		String path
		) {
	public static ErrorResponse errorBuilder(HttpStatus status,
			HttpServletRequest request,
			RuntimeException e
			) {
		return new ErrorResponse(
				Instant.now(),
				status.value(),
				e.getMessage(),
				status.name(),
				request.getRequestURI());
	}
	

}
