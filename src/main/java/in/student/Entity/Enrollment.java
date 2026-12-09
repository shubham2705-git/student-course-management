package in.student.Entity;

import java.time.Instant;
import java.time.LocalDate;

import in.student.enums.EnrollmentStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "enrollments")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Enrollment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY)
	private Student student;
	
	@ManyToOne(fetch = FetchType.LAZY)
	private Course course;
	
	@Column(name="enrollment_date", nullable = false)
	private LocalDate enrollmentDate;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private EnrollmentStatus status;
	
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





















