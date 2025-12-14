package com.dao;

import java.util.List;

import com.entities.Student;

public interface StudentDao {

	public int insertStudent(Student student);
	
	public Student getStudentById(int id);
	
	public List<Student> getAllStudents();
	
	public int updateStudent(Student student);
	
	public int deleteStudent(int id);
	
}
