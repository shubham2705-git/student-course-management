package in.student.exception;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import in.student.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(DuplicateEmailException.class)
	public ErrorResponse handleDuplicateEmailException(DuplicateEmailException e,
			HttpServletRequest request) {
		return ErrorResponse.errorBuilder(HttpStatus.CONFLICT, request, e);		
	}
	@ExceptionHandler(GenderTypeException.class)
	public ErrorResponse handleGenderTypeException(GenderTypeException e,
			HttpServletRequest request) {
		return ErrorResponse.errorBuilder(HttpStatus.BAD_REQUEST, request, e);		
	}
	@ExceptionHandler(OperationNotSupportedException.class)
	public ErrorResponse handleOperationNotSupportedException(OperationNotSupportedException e,
			HttpServletRequest request) {
		return ErrorResponse.errorBuilder(HttpStatus.NOT_IMPLEMENTED, request, e);		
	}
	@ExceptionHandler(ResourceNotFoundException.class)
	public ErrorResponse handleResourceNotFoundException(ResourceNotFoundException e,
			HttpServletRequest request) {
		return ErrorResponse.errorBuilder(HttpStatus.NOT_FOUND, request, e);		
	}
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ErrorResponse handleMethodArgumentNotValidException(MethodArgumentNotValidException e,
			HttpServletRequest request) {
		StringBuilder message = new StringBuilder();
//		BindingResult bindingResult = e.getBindingResult();
		List<FieldError> errors = e.getBindingResult().getFieldErrors();
		for(FieldError error : errors) {
			message.append(error.getField()).append(": ")
			.append(error.getDefaultMessage())
			.append(": ");
		}
		return ErrorResponse.errorBuilder(HttpStatus.BAD_REQUEST,
				request, 
				new RuntimeException(message.toString()));
	} 
}
