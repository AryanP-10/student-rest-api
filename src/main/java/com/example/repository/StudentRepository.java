package com.example.repository;

import java.sql.*;
import java.util.*;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import com.example.domain.Student;

@Repository
public class StudentRepository {

	@Value("${spring.datasource.url}")
	private String url;

	@Value("${spring.datasource.username}")
	private String username;

	@Value("${spring.datasource.password}")
	private String password;

	private Connection getConnection() throws Exception {

		return DriverManager.getConnection(url, username, password);
	}

	public Student save(Student student) throws Exception {

		Connection con = getConnection();

		String sql = "INSERT INTO student VALUES(?,?,?,?,?)";

		PreparedStatement ps = con.prepareStatement(sql);

		ps.setInt(1, student.getId());

		ps.setString(2, student.getName());

		ps.setString(3, student.getEmail());

		ps.setString(4, student.getBranch());

		ps.setDouble(5, student.getCgpa());

		ps.executeUpdate();

		con.close();

		return student;
	}

	public List<Student> findAll() throws Exception {

		List<Student> list = new ArrayList<>();

		Connection con = getConnection();

		Statement st = con.createStatement();

		ResultSet rs = st.executeQuery("SELECT * FROM student");

		while (rs.next()) {

			Student s = new Student();

			s.setId(rs.getInt("id"));

			s.setName(rs.getString("name"));

			s.setEmail(rs.getString("email"));

			s.setBranch(rs.getString("branch"));

			s.setCgpa(rs.getDouble("cgpa"));

			list.add(s);
		}

		con.close();

		return list;
	}

	public Student findById(int id) throws Exception {

		Connection con = getConnection();

		String sql = "SELECT * FROM student WHERE id=?";

		PreparedStatement ps = con.prepareStatement(sql);

		ps.setInt(1, id);

		ResultSet rs = ps.executeQuery();

		Student s = null;

		if (rs.next()) {

			s = new Student();

			s.setId(rs.getInt("id"));

			s.setName(rs.getString("name"));

			s.setEmail(rs.getString("email"));

			s.setBranch(rs.getString("branch"));

			s.setCgpa(rs.getDouble("cgpa"));
		}

		con.close();

		return s;
	}

	public String delete(int id) throws Exception {

		Connection con = getConnection();

		String sql = "DELETE FROM student WHERE id=?";

		PreparedStatement ps = con.prepareStatement(sql);

		ps.setInt(1, id);

		ps.executeUpdate();

		con.close();

		return "Student deleted";
	}

	public List<Student> findByBranch(String branch) throws Exception {

		List<Student> list = new ArrayList<>();

		Connection con = getConnection();

		String sql = "SELECT * FROM student WHERE branch=?";

		PreparedStatement ps = con.prepareStatement(sql);

		ps.setString(1, branch);

		ResultSet rs = ps.executeQuery();

		while (rs.next()) {

			Student s = new Student();

			s.setId(rs.getInt("id"));

			s.setName(rs.getString("name"));

			s.setEmail(rs.getString("email"));

			s.setBranch(rs.getString("branch"));

			s.setCgpa(rs.getDouble("cgpa"));

			list.add(s);
		}

		con.close();

		return list;
	}
}