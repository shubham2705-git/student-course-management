package in.student.exception;

public class OperationNotSupportedException extends RuntimeException {
	public OperationNotSupportedException(String msg) {
		super(msg);
	}
}
