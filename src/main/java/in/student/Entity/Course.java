package in.student.Entity;

import java.time.Instant;
import java.util.List;

import in.student.enums.CourseStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Course {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="course_name", nullable = false, length = 40)
	private String courseName;
	
	@Column(name="course_code", nullable=false, unique=true, length = 30)
	private String courseCode;
	
	@OneToMany(mappedBy="course", fetch=FetchType.LAZY)
	private List<Enrollment> enrollments;
	
	@Column(name="duration_in_months",nullable = false)
	private Integer durationInMonths;
	
	@Column(name="course_description", length = 500)
	private String courseDescription;
	
	@Column(nullable = false)
	private Double fees;
	
	@Column(name="max_students", nullable = false)
	private Integer maxStudents;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private CourseStatus status;
	
	@Column(name="created_at", nullable = false, updatable = false)
	private Instant createdAt;
	
	@Column(name="updated_at", nullable = false)
	private Instant updatedAt;
	
	@PrePersist
	protected void onCreate() {
		Instant now = Instant.now();
		setCreatedAt(now);
		setUpdatedAt(now);
	}
	@PreUpdate
	protected void onUpdate() {
		setUpdatedAt(Instant.now());
	}
	
}
















