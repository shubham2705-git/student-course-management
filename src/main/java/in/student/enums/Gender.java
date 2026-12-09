package in.student.enums;

public enum Gender {
	// by default it will be Ordinal value which means female=0, male=1, others=2
	// we have to change it to String using @Enumerated(EnumType.STRING) in that field
	FEMALE,
	MALE,
	OTHERS
}
