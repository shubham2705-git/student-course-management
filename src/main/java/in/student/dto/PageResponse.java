package in.student.dto;

import java.util.List;

public record PageResponse<T>(
		List<T> content,
		boolean isEmpty,
		boolean first,
		boolean last,
		Integer numberOfElements,
		Long totalElements,
		Integer totalPages
		) {

}
