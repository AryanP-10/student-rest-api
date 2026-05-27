package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.domain.Student;
import com.example.exception.StudentNotFoundException;
import com.example.repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	private StudentRepository repository;

	public Student saveStudent(Student student) throws Exception {

		return repository.save(student);
	}

	public List<Student> getStudents() throws Exception {

		return repository.findAll();
	}

	public Student getStudentById(int id) throws Exception {

		Student student = repository.findById(id);

		if (student == null) {
			throw new StudentNotFoundException("Student not found");
		}

		return student;
	}

	public String deleteStudent(int id) throws Exception {

		return repository.delete(id);
	}

	public List<Student> getStudentsByBranch(String branch) throws Exception {

		return repository.findByBranch(branch);
	}
}