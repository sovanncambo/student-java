package entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Student {
	private int id;
	private String name;
	private Gender gender;
	private LocalDate DOB;
	private LocalDateTime createdAt;
	
	public Student() {
		super();
	}
	
	public Student(int id, String name, Gender gender, LocalDate dOB, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.name = name;
		this.gender = gender;
		DOB = dOB;
		this.createdAt = createdAt;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", gender=" + gender + ", DOB=" + DOB + ", createdAt="
				+ createdAt + "]";
	}
	
	public String toFile() {
		return id + "," + name + "," + gender + "," + DOB + ","+ createdAt;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Gender getGender() {
		return gender;
	}

	public void setGender(Gender gender) {
		this.gender = gender;
	}

	public LocalDate getDOB() {
		return DOB;
	}

	public void setDOB(LocalDate dOB) {
		DOB = dOB;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	
	
	
	
	
}
