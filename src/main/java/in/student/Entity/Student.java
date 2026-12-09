package in.student.Entity;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.StructuredTaskScope.FailedException;

import in.student.enums.Gender;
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
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="students")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Student {
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="student_id_generator")
	@SequenceGenerator(name="student_id_generator",
	initialValue = 101, 
	allocationSize = 1, 
	sequenceName="student_id_sequence")
	private Long id;
	
	@Column(name="first_name", nullable=false, length = 50)
	private String firstName;
	
	@Column(name="last_name",length = 50)
	private String lastName;
	
	@Column(unique=true, nullable = false, length=100)
	private String email;
	
	@Column(nullable = false, unique = true, length=15)
	private String phone;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable=false, length=10)
	private Gender gender;
	
	@OneToMany(mappedBy="student", fetch=FetchType.LAZY)
	private List<Enrollment> enrollments;
	
	@Column(nullable = false)
	private String address;
	
	@Column(nullable = false)
	private LocalDate dob;
	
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




















