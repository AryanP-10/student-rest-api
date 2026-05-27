package com.example.domain;

import jakarta.validation.constraints.*;

public class Student {

	@Min(value = 1, message = "Id must be greater than 0")
	private int id;

	@NotBlank(message = "Name cannot be empty")
	private String name;

	@Email(message = "Invalid email format")
	@NotBlank(message = "Email required")
	private String email;

	@NotBlank(message = "Branch required")
	private String branch;

	@DecimalMin(value = "0.0")
	@DecimalMax(value = "10.0")
	private double cgpa;

	public Student() {
	}

	public Student(int id, String name, String email, String branch, double cgpa) {

		this.id = id;
		this.name = name;
		this.email = email;
		this.branch = branch;
		this.cgpa = cgpa;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public double getCgpa() {
		return cgpa;
	}

	public void setCgpa(double cgpa) {
		this.cgpa = cgpa;
	}
}