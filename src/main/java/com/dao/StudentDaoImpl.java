package com.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.entities.Student;

@Component
public class StudentDaoImpl implements StudentDao {
	
	@Value("#{getJdbcTemplate}")
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	RowMapper<Student> rm;
	
	public int insertStudent(Student student) {
		
		String query = "insert into student (id, name, city) values (?, ?, ?)";

		return jdbcTemplate.update(query, student.getId(), student.getName(), student.getCity());
		
	}

	@Override
	public Student getStudentById(int id) {
		
		String query = "select * from student where id=?";
		
		return jdbcTemplate.queryForObject(query, rm, id);
		
	}

	@Override
	public List<Student> getAllStudents() {
		
		String query = "select * from student";
		
		return jdbcTemplate.query(query, rm);
		
	}

	@Override
	public int updateStudent(Student student) {
		
		String query = "update student set name=?, city=? where id=?";
		
		return jdbcTemplate.update(query, student.getName(), student.getCity(), student.getId());
	}

	@Override
	public int deleteStudent(int id) {

		String query = "delete from student where id=?";
		
		return jdbcTemplate.update(query, id);
	}

}
