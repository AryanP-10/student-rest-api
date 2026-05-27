package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.example.domain.Student;
import com.example.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
@Validated
public class StudentController {

	@Autowired
	private StudentService service;

	@PostMapping
	public Student saveStudent(@Valid @RequestBody Student student) throws Exception {

		return service.saveStudent(student);
	}

	@GetMapping
	public List<Student> getStudents() throws Exception {

		return service.getStudents();
	}

	@GetMapping("/{id}")
	public Student getStudent(@PathVariable int id) throws Exception {

		return service.getStudentById(id);
	}

	@DeleteMapping("/{id}")
	public String deleteStudent(@PathVariable int id) throws Exception {

		return service.deleteStudent(id);
	}

	@GetMapping("/branch/{branch}")
	public List<Student> getByBranch(@PathVariable String branch) throws Exception {

		return service.getStudentsByBranch(branch);
	}
}